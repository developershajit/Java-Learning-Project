
package thread_package;


public class Interface_Multitaksing_Test {
    
    public static void main (String[] args){
        
        
        Interface_Multithreading obj = new Interface_Multithreading();
        
         C obj2 = new C();
        
        
        Thread interfaceDemo = new Thread(obj);
      Thread interfaceDemo2 = new Thread(obj2);
                 
                 
                  
                 interfaceDemo.start();
                interfaceDemo2.start();
         
         
         
        
        
        
        
        
        
        
        
        
    }
    
    
    
    
    
    
}
