
package server_networking_programming;

import java.util.concurrent.BlockingQueue;
import java.util.logging.Level;
import java.util.logging.Logger;


public class Consumer_Demo implements Runnable{ // Create a Consumer_Demo Class Start in java Programme
    
    
        BlockingQueue<String> queue; // Instant Variable in java programme
        String name; // Instant Variable in java Programme
        Thread thread; // Instant Refarance object in java Programme
        

    public Consumer_Demo(BlockingQueue queue , String name ) { // Create a Consturctor Start in java Programme
        thread = new Thread(this);
        this.queue = queue; // Local Variable in java programme
        this.name = name; // Local Variable in java programme
        thread.start(); // Local Refarance Object in java programme
        
        
    } // Crate a Consturctor End in java Programme 
    

    @Override
    public void run() { // Runnable Interface implements to abustract run Method override Start in the java programme
        
        while (true) {  // while loop always ture Start in the java programme           
            
       
        try { // Exception Handaling in try / catch block Start in the java programme
           
            if (queue.isEmpty()) { // if statment / or Controll flow in start in java programme
                
                System.out.println("Queue is Empty.....");
                
                Thread.sleep(2000);
                
            } // if statment / or Controll flow end in java programme
            
            
            System.out.println(name+" : Got : "+queue.take());
            
            Thread.sleep(1000);
            
        } catch (InterruptedException e) {
            
            e.printStackTrace();
            
        } // Exception Handaling in try/catch block End in the java programme
        
        
 
} // Runnable Interface implements to abustract run method override End in the java programme
    
     } // while loop always ture carlybrase breket End in the java programme

  } // Create a Consumer_Demo Class End in the java programme
