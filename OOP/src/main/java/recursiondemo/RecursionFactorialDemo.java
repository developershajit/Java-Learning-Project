
package recursiondemo;


public class RecursionFactorialDemo {
    
    
    
    //Create a Recursion Factorial  in java Programme  Start
   
    int fact(int n){
        
        if (n==1) {
            
             return 1;
        }
     
        else {
            
              return n*fact(n-1);
        }
           
         
   
    }
    
    // Create a Recursion Factorial in java programme end 
    
    
}
