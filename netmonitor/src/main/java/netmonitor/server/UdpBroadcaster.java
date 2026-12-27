package netmonitor.server;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;
import java.nio.charset.StandardCharsets;

public class UdpBroadcaster implements AutoCloseable {
  private static final int PORT_UDP = 6000;

  private final ClientRegistry registry;
  private final DatagramSocket socket;

  public UdpBroadcaster(ClientRegistry registry) throws SocketException {
    this.registry = registry;
    this.socket = new DatagramSocket(PORT_UDP);
  }

  public synchronized void enviarGlobal(String missatge) {
    byte[] dades = missatge.getBytes(StandardCharsets.UTF_8);

    for (ClientInfo client : registry.obtenirCopiaClients()) {
      try {
        InetAddress adreca = InetAddress.getByName(client.getIp());
        DatagramPacket paquet = new DatagramPacket(dades, dades.length, adreca, client.getPortUdp());
        socket.send(paquet);
      } catch (IOException e) {
        System.out.println("Error enviant UDP a " + client.getIp() + ":" + client.getPortUdp() + ": " + e.getMessage());
      }
    }
  }

  @Override
  public void close() {
    socket.close();
  }
}
