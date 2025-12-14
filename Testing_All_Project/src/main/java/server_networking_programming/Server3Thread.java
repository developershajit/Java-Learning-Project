
package server_networking_programming;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;


public class Server3Thread implements Runnable{
    
    Socket clintSocket;
    Thread thread;

    
    public Server3Thread(Socket clintSocket) {
        
      thread = new Thread(this);
      this.clintSocket = clintSocket;
      thread.start();
        
        
    }
  
    
    @Override
    public void run() {
        
        
           try {
               
               
                     ObjectInputStream InputReceived = new ObjectInputStream(clintSocket.getInputStream());
            
                     ObjectOutputStream OutputSend = new ObjectOutputStream(clintSocket.getOutputStream());
                     
               
               while (true) {                
                
               
                    Object message = InputReceived.readObject();
                    
                    if (message == null) 
                        
                        break;
               
                    
                    System.out.println("From Clint :"+message);
                    
                   
                  Scanner input = new Scanner(System.in);
                
                   System.out.print("Chat Now :");
                  Object Message = input.nextLine();
                
                 OutputSend.writeObject(Message);
                 OutputSend.flush();
            
        } 
               
        } catch (IOException | ClassNotFoundException  ex) {
            
                  ex.printStackTrace();
            
                 } try {
                     
            clintSocket.close();
                     
        } catch (IOException e) {
            
            e.printStackTrace();
        }
                
               
            }
            
      
        
    }
    
    

