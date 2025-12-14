
package server_networking_programming;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;


public class ServerThread_Demo implements Runnable {
    
    Socket cliSocket; // Instant Refarance Object
    Thread thread; // Instant Refarance Object
    

    public ServerThread_Demo(Socket clintSocket) { // Create a Consturctor ServerThread_Demo Start
       
        thread = new Thread(this); // Thread Class Object Create  and thread refrance Object data store
       this.cliSocket = clintSocket; // Socket pass in to Consturctor Received Changing the socket name clintsocket
       thread.start(); // start() the Thread Class Method 
        
    
    } // Consturctor End
    
    
    @Override
   synchronized public void run() {  // Thread Class abustruct Method override in java programme
       
        
        try { // try catch block in Exception Handaling in java Programme
            
            ObjectInputStream inputReceived = new ObjectInputStream(cliSocket.getInputStream()); // Clint Send to Server Received in ObjectInPutStream Class helping in java Programme
            ObjectOutputStream outputSend = new ObjectOutputStream(cliSocket.getOutputStream());// Server Send to Clint Received in ObjectOutPutStream Class helping in java programme
            
            
            
            while (true) { // while loop always contune Start in java Programme         
                
                Object clintMessage = inputReceived.readObject(); // Server Received to Clint
                
                if (clintMessage == null)  
                    
                   break;
               
                
                System.out.println("From Clint = "+Server2_Demo.count+" : "+clintMessage); // Printing in Clint Message
                
//                String ClintUpperCaseMessage = (String) clintMessage; // Type casting Clint Message 
//                
//                 ClintUpperCaseMessage = ClintUpperCaseMessage.toUpperCase(); // Clint Message to UpperCase 
//                 
                  Scanner input = new Scanner(System.in);
                  
                  System.out.print("Clint Message Reply : ");
                  Object message = input.nextLine();

                 
                 outputSend.writeObject(message); // Server sent to Clint
          
                Server2_Demo.count++;
                
               
                 
            } // while loop end
            
            
        } catch (IOException  |ClassNotFoundException e ) { // catch block Exception Handaling print
            
            e.printStackTrace();
        
        } // catch end
        
        try {
             cliSocket.close();
             
        } catch (Exception e) {
           
            e.printStackTrace();
        }
        
       
        
    } // run method end
    
    
    
} // ServerThread_Demo end
