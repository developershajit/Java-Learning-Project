
package exception_handaling;


public class Throws_Exception_Demo {
    
    
    public static void main(String[] args){
        
        
     Throws_Exception_Demo excep = new Throws_Exception_Demo();
     
     
        try {
              excep.excepiton(20);
              
        } catch (ArithmeticException e) {
            
            e.printStackTrace();
            
            
        }
        

   
     
        
    }
    
    
    void excepiton(int vot) throws ArithmeticException {
        
        
        if (vot<18) {
            
           throw new ArithmeticException("In Valid voter");
          
        }  else System.out.println("Valid Voter");
        
    
        
    }
    
    
    
    
}
