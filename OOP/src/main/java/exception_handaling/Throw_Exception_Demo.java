
package exception_handaling;


public class Throw_Exception_Demo {
    
    public static void main(String[] args) {
        
        
    Throw_Exception_Demo obj = new Throw_Exception_Demo();
    
        try {
              obj.exception(18);
              
        } catch (ArithmeticException e) {
            
            e.printStackTrace();
            
        }
    
  
        
        
        
    }
    
    
         void exception (int age){
             
             
             if (age<=17) {
                 
                
                 throw new ArithmeticException("Under age");
                 
             } else System.out.println(" Valid age you");
    
       
        
    }
         
      
       
    
    
}
