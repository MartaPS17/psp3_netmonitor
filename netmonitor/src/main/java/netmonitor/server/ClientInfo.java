package netmonitor.server;
public class ClientInfo {
  private final String ip;
  private final int port ;
  private final String nom;

  public ClientInfo(String ip, int port, String nom){
    this.ip = ip;
    this.port = port;
    this.nom = nom;
  }

}
