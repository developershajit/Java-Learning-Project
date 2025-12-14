
package thread_package;


public class Interface_Multithreading implements Runnable {

    @Override
    public void run() {
        
        
        for (int i = 1; i<= 10; i++) {
            
            System.out.println("##");
            
            try {
                
                Thread.sleep(500);
                
            } catch (Exception e) {
                
                e.printStackTrace();
            }
            
            
        }
        
      
        
    } // End the Override run Method in the java programme 
    
    
    
            
    
}  // Interface_Multithreading Class End in the Java programming


// ====================================================================================================================================

// Created New Class in the Java programmeing














