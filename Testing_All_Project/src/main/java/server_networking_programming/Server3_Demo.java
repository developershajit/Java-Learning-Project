
package server_networking_programming;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;


public class Server3_Demo {
    
    public static void main(String[] shajit) throws IOException{
        
        ServerSocket serverSocket = new ServerSocket(33333);
        
         System.out.println("Server Started....."); 
        
        
        while (true) {            
      
        Socket socket = serverSocket.accept();
        
        System.out.println("Clint Connected...");
        
        new Server3Thread(socket);
        
         }
        
    }
    
}
