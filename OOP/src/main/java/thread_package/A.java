
package thread_package;

import java.util.logging.Level;
import java.util.logging.Logger;


public class A extends Thread {

    @Override
    public void run() {
        
     
                      for (int i = 1; i <= 10; i++) {
               
               System.out.println("AA");
               
            try {
               
            
              sleep(1000);
            
         
            } catch (InterruptedException ex) {
                
                
                ex.printStackTrace();
                
                
            }
            
            
        
       
    }
    
    
    
     }
    
    
    
}
