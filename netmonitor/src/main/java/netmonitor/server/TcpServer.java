package netmonitor.server;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
public class TcpServer {
  public static void main(String[] args) throws IOException{
    final int PORT = 5000;
    ExecutorService pool = Executors.newCachedThreadPool();

      ClientRegistry registry = new ClientRegistry();

      try (ServerSocket servidor = new ServerSocket(PORT);
        UdpBroadcaster broadcaster = new UdpBroadcaster(registry)){
        while (true) {
          Socket clientSocket = servidor.accept();
          pool.execute(new ClientHandler(clientSocket, registry, broadcaster));

        }
      }
    }
  }
