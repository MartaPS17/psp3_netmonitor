package netmonitor.server;

import java.net.InetAddress;

public class ClientInfo {
  private final String ip;
  private final int portUdp;


  public ClientInfo(InetAddress ip, int portUdp){
    this.ip = ip.getHostAddress();
    this.portUdp = portUdp;

  }

  public String getIp(){return ip;}
  public int getPortUdp(){return portUdp; }


}
