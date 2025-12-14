
package lamda_expression;

@FunctionalInterface
public interface Student  { // Functional Interface in java Programming
    
  String Name(String name);
  
   default void print(){ // Default Method in java Programme
     
     System.out.println("This is Lamda Expression");
             
      
      
  }
  
 
    
    
}
