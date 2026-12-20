package netmonitor.server;

import java.net.Socket;

public class ClientHandler implements Runnable {
  private final Socket socket;

    public ClientHandler(Socket socket){
      this.socket = socket;
    }

      @Override
      public void run(){
        String ip = socket.getInetAddress().getHostAddress();
        System.out.println("Client connectat desde...IP : " + "" + socket + " .");

        
    }

  }

