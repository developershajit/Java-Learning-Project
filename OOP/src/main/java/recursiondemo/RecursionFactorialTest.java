
package recursiondemo;


public class RecursionFactorialTest {
    
   public static void main(String[] args){
       
      int Factorial;       
       // Create a Recursion Object in java programme
       RecursionFactorialDemo fact = new RecursionFactorialDemo();
       
       Factorial = fact.fact(5);
       
       // Printitn a Recrusion Method valve in java progrmme
       System.out.println("Factorial Multification = "+Factorial);
       
      Factorial = fact.fact(4);
      
       System.out.println("Factorial Multification = "+Factorial);
       
      Factorial = fact.fact(6);
      
       System.out.println("Factorial Multification = "+Factorial);
       
      
       
   } 
   
    
}
