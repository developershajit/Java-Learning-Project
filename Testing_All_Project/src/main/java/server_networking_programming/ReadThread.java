
package server_networking_programming;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.logging.Level;
import java.util.logging.Logger;


public class ReadThread implements Runnable{
    
    ObjectInputStream Received;
    String name;
    Thread thread;
    
    

    public ReadThread(ObjectInputStream Received, String name) {
        
        thread = new Thread(this);
        this.Received = Received;
        this.name = name;
        thread.start();
        
    }

    
    
    
    @Override
    public void run() {
        
         while (true) {            
            
       
        try {
            
          Object clintMessage = Received.readObject();
            
              System.out.println(name+clintMessage);
            
        } catch (IOException | ClassNotFoundException ex) {
           
        } 
        
        
        
         }
               
              
        
        
    }
    
    
    
    
}
