package netmonitor.server;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.time.LocalTime;

public class ClientHandler implements Runnable {
  private final Socket socket;
  private final ClientRegistry registry;
  private final UdpBroadcaster broadcaster;

  public ClientHandler(Socket socket, ClientRegistry clientRegistry, UdpBroadcaster udpBroadcaster){
    this.socket = socket;
    this.registry = clientRegistry;
    this.broadcaster = udpBroadcaster;
  }

  @Override
  public void run(){
    ClientInfo info = null;
    try (Socket s = socket;
      BufferedReader entrada = new BufferedReader(new InputStreamReader(s.getInputStream()));
      PrintWriter sortida = new PrintWriter(s.getOutputStream(), true)){

        // --- handshake ---
        String missatge = entrada.readLine();
        String[] parts = missatge.split(" ");

        if (parts.length != 2 || !parts[0].equals("UDPPORT")){
          System.out.println("Handshake incorrecte: " + missatge);
          return;
        }
        int portUdp = Integer.parseInt(parts[1]);

        info = new ClientInfo(s.getInetAddress(), portUdp);
        registry.registrarClient(info);

        String ip = s.getInetAddress().getHostAddress();
        broadcaster.enviarGlobal("NEW_CLIENT|" + ip + " s'ha connectat");
        int total = registry.getLlistaClients();
        broadcaster.enviarGlobal("TOTAL|Actualment hi ha " + total + " clients connectats");

        // --- bucle de comandes ---
        while (true) {
            String linia = entrada.readLine();
            if (linia == null) break;

            String[] comanda = linia.split(" ", 2);

            switch (comanda[0]) {
                case "TIME":
                    sortida.println(LocalTime.now());
                    break;

                case "ECHO":
                    sortida.println("OK");
                    broadcaster.enviarGlobal("MSG|" + ip + ": " + comanda[1]);
                    break;

                case "COUNT":
                    sortida.println("CLIENTS|" + registry.getLlistaClients());
                    break;

                case "BYE":
                    sortida.println("BYE");
                    return;
                
                case "SHUTDOWN":
                  if(s.getInetAddress().isLoopbackAddress()){
                    broadcaster.enviarGlobal("SERVERDOWN|Servidor s'apaga.");
                    System.exit(0);    

                  } else {
                    sortida.println("ERROR|Permís denegat per aturar servidor.");
                  }
                  break;
                  
                default:
                    sortida.println("ERROR|Comanda desconeguda");
            }
        }

    } catch (IOException e){
      System.out.println("Error amb el client: " + e.getMessage());
    } finally {
      if (info != null){
        registry.eliminarClient(info);
        String ip = socket.getInetAddress().getHostAddress();
        broadcaster.enviarGlobal("CLIENT_LEFT | " + ip + " desconnectat. TOTAL DE CLIENTS...| " + registry.getLlistaClients() + " .");
      }
    }
  }
}
