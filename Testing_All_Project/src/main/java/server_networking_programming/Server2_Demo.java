
package server_networking_programming;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;


public class Server2_Demo  {
    
     static int count = 1;
     
    public static void main(String[] args) throws IOException {
         
        
        ServerSocket serverSocket = new ServerSocket(22222); // Create a ServerSoket in java programme
        
        System.out.println("Server Started....");
        
     
        
        while (true) {      
            
            Socket socket = serverSocket.accept();
            
            System.out.println("Clint Connected...."); 
            
            new ServerThread_Demo(socket); // new server Thread Start.....
            
         
        }
        
        
        
        
        
        
        
    }
    
    
    
}
