package netmonitor.server;

import java.util.ArrayList;
import java.util.List;

public class ClientRegistry {
  private final List<ClientInfo> llistaClients = new ArrayList<>();

  synchronized void registrarClient(ClientInfo info){
    llistaClients.add(info);
  }

  synchronized void eliminarClient(ClientInfo info){
    llistaClients.remove(info);
  }

  synchronized int getLlistaClients(){
    return llistaClients.size();
  }

  synchronized List<ClientInfo> obtenirCopiaClients(){
    return new ArrayList<>(llistaClients);
  }

}
