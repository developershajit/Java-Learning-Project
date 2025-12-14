
package server_networking_programming;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;


public class Clint3_Demo { // Create a Clint_Demo Class in the Java programming
    
    public static void main(String[] shajit) throws IOException{ 
        
        System.out.println("Clint Started...");
        
         Socket socket = new Socket("127.0.0.1",33333);
         
         System.out.println("Clint Connected...");
         
        
         
         
         ObjectOutputStream Send = new ObjectOutputStream(socket.getOutputStream());
         
         ObjectInputStream Received = new ObjectInputStream(socket.getInputStream());
         
          
             
             new WriteThread(Send, "clint:1 ");
             
             new ReadThread(Received,"clint :1 ");

//
//          while (true) {            
//            
//              
//              Scanner input = new Scanner(System.in);
//              
//              System.out.print("Chat Now : ");
//              
//              Object Message = input.nextLine();
//              
//              Send.writeObject(Message);
//              
//            try {
//                
//                System.out.println("From Server : "+Received.readObject());
//                
//            } catch (ClassNotFoundException ex) {
//                
//               ex.printStackTrace();
//            }
              
              
              
              
              
    //    }
             
     
        
        
        
    } 
    
   
    
    
} // Class in End =========================================
