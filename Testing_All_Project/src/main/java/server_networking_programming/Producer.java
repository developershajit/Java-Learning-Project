
package server_networking_programming;

import java.util.concurrent.BlockingQueue;
import java.util.logging.Level;
import java.util.logging.Logger;


public class Producer implements Runnable{
 
    
    BlockingQueue<String> queue;
    Thread thread;
    String name;

    public Producer(BlockingQueue<String> queue, String name) { // create a Consturctor in java programme
        
        thread = new Thread(this);
        this.name = name;
        this.queue = queue;
        thread.start();
        
    }
    
   @Override
    public void run() {
        
        int i = 1;
        
        while (true) {    
            
            try {
                
                if (queue.size()>=7) {
                    
                    System.out.println("Queue is full");
                    
                    Thread.sleep(2000);
                    
                }
                
                queue.put("cake "+i);
                
                System.out.println(name+": Create cake "+i);
                
                       i++;
                Thread.sleep(300);
                
         
                
            } catch (InterruptedException ex) {
               ex.printStackTrace();
            }
           
       }
        
     
        
      
    }
    
    
    
}
