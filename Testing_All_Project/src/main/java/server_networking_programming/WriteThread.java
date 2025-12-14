
package server_networking_programming;

import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;


public class WriteThread implements Runnable{
    
    ObjectOutputStream Send;
    String name;
    Thread thread;

    public WriteThread(ObjectOutputStream Send, String name) {
        
        thread = new Thread(this);
        this.Send = Send;
        this.name = name;
        thread.start();
      
    }

   
    
    @Override
    public void run() {
        
         Scanner input = new Scanner(System.in);
        
        while (true) {         
            
           
             System.out.print("Chat Now :");
            Object Message = input.nextLine();
            
            try {
                Send.writeObject(name+Message);
                Send.flush();
                
            } catch (IOException ex) {
                
                ex.printStackTrace();
                
            }
            
            
        }
      
        
        
        
        
        
    }
    
    
    
    
    
    
    
    
}
