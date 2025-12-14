
package thread_package;


public class B extends Thread{

    @Override
    public void run() {
        
             for (int i = 1; i <= 10; i++) {
                    
         
            System.out.println("BB");
            
            try {
                
            
               sleep(1000);
                
               
            } catch (Exception e) {
                
                System.out.println(e);
                
            }
            
        }
       
   
    
     }
    
}
