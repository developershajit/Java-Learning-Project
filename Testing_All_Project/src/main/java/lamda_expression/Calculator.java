

package lamda_expression;

@FunctionalInterface

public interface Calculator { // funtional Interface in java Programming
    
    
    
   int calculate(int a, int b ); // Abstract method in java programme
   
 
   
   
   default void  display(){ // default method in java programme
       
       System.out.println("This is Interface Class");
       
       
   }
   
   
   
    
    
}
