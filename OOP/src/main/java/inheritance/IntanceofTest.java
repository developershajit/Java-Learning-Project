
package inheritance;


public class IntanceofTest {
    
    public static void main(String[] args) {
        
   // A Object Create a  Animal Class
   
   Animal_intanceof_Operator A = new Animal_intanceof_Operator();
   
   // P Object Create a Person Class
   Person_Intanceof_OParator P = new Person_Intanceof_OParator();
   
   // T Object Create a Teacher Class
   Teacher_Intanceof_Operator T = new Teacher_Intanceof_Operator();
        
   // Print intanceof Operator in java programme
   
        System.out.println( A instanceof Animal_intanceof_Operator);
        
        System.out.println(P instanceof Person_Intanceof_OParator);
        
        System.out.println(T instanceof Teacher_Intanceof_Operator);
        
        System.out.println(P instanceof Animal_intanceof_Operator);
        
        System.out.println(T instanceof Animal_intanceof_Operator);
        
        System.out.println(T instanceof Person_Intanceof_OParator);
        
        System.out.println(P instanceof Teacher_Intanceof_Operator);
        
        System.out.println(A instanceof Person_Intanceof_OParator);
        
        System.out.println(A instanceof Teacher_Intanceof_Operator);
        
        
        
    }
    
    
    
}
