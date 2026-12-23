package netmonitor.server;

import java.net.InetAddress;

public class ClientInfo {
  private final InetAddress ip;
  private final int portUdp ;
  private final String nom;

  public ClientInfo(InetAddress ip, int portUdp, String nom){
    this.ip = ip;
    this.portUdp = portUdp;
    this.nom = nom;
  }

  public InetAddress getIp(){return ip;}
  public int getPortUdp(){return portUdp; }


}
