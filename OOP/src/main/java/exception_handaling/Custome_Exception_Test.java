
package exception_handaling;

import java.util.logging.Level;
import java.util.logging.Logger;


public class Custome_Exception_Test {
    
    
    public static void main(String[] args) {
        
        
        
        
        try {
            
            new Custome_Exception_Test().calculate(0, 10);
            
        } catch (Custome_Exception_Demo e) {
            
           e.printStackTrace();
           
        }
        
        
        
    }
    
    
    void calculate(int a , int b)throws Custome_Exception_Demo{
        
        if (a==0 || b==0) {
            
            throw new Custome_Exception_Demo("in valid number");
          
        } else System.out.println(a+"/"+b+" = "+a/b);
        
        
    }
    
    
}
