
package server_networking_programming;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;


public class Server_Demo {
    
    public static void main(String[] args) throws IOException{
        
        
  // Create a ServerSocket in java Programming
  
      ServerSocket serverSocket = new ServerSocket(64560);
       System.out.println("Server Started...");
     
       int count = 1;
       
      while (true) {            
            
     
        Socket socket = serverSocket.accept();
        ObjectInputStream ois = new ObjectInputStream(socket.getInputStream());
        ObjectOutputStream oos = new ObjectOutputStream(socket.getOutputStream());
       
          try {
              
                Object clintMessage = ois.readObject();// Received to clint
                
               System.out.println("From Clint "+count+" : "+clintMessage);
                      
         
                String servermessage = (String) clintMessage;
                servermessage = servermessage.toUpperCase();
          
          
               oos.writeObject(servermessage); //send to clint
          
        
          
               } catch (ClassNotFoundException e) {
                e.printStackTrace();
               }
    
          
               count++;
        
               }
        
      
        
    }
    
}
