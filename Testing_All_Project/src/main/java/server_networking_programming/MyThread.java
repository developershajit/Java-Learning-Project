
package server_networking_programming;

import java.util.logging.Level;
import java.util.logging.Logger;

public class MyThread implements Runnable{

    
    Thread thread;
    
    
    int num;
    
    public MyThread(int num) { // create a consturctor in java Programme
        
     thread =  new  Thread(this);
     this.num = num;  
     
     thread.start();
    
    }

    @Override
    public void run() {
        
        for (int i = 1; i <=10; i++) {
            
            System.out.println(num+" = clid thread : "+i);
            
            try {
                Thread.sleep(500);
                
            } catch (InterruptedException ex) {
                ex.printStackTrace();
            }
            
            
        }
        
        
       
    }
    
    

  
}





