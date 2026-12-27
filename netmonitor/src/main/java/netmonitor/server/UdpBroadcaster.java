package netmonitor.server;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;

public class UdpBroadcaster {
  private final ClientRegistry registry;
  private final DatagramSocket socket;

  public UdpBroadcaster(ClientRegistry registry) throws SocketException {
    this.registry = registry;
    this.socket = new DatagramSocket();
  }

  public void enviarGlobal(String missatge) {
    byte[] dades = missatge.getBytes();

    for (ClientInfo client : registry.obtenirCopiaClients()) {
      try {
        InetAddress adreca = InetAddress.getByName(client.getIp());
        DatagramPacket paquet = new DatagramPacket(dades, dades.length, adreca, client.getPortUdp());
        socket.send(paquet);
      } catch (IOException e) {
        System.out.println("Error enviant UDP a " + client.getIp() + ": " + e.getMessage());
      }
    }
  }
}
