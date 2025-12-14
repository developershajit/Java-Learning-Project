
package com.abtech.ai.javastart;


public class BreakContinueDemo {
    
    public static void main(String[] args) {
        
        
        for(int i=1; i<=50; i++){
            
            if(i==20){
                
               continue;
            }
            
            if (i>40) {
                
                break;
            }
                
               
            
            System.out.println(i);
        }
        
        
        
    }
  
}
