package netmonitor.client;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.SocketException;

public class UdpNotificationListener implements Runnable {
  private final DatagramSocket socketUdp;

  public UdpNotificationListener(DatagramSocket socketUdp) {
    this.socketUdp = socketUdp;
  }

  @Override
  public void run(){
    byte[] buffer = new byte[1024];
    try{
    while(!socketUdp.isClosed()){
      DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
      socketUdp.receive(packet);

      String missatge = new String (packet.getData(), 0, packet.getLength());
      System.out.println("ALERTA UDP --" + missatge);
      }

    } catch (SocketException e){

    } catch (java.io.IOException e){
      System.err.println("Error rebent UDP:" + e.getMessage());
    }

  }

}
