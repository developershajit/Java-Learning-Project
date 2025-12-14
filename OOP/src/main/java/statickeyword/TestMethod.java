
package statickeyword;


public class TestMethod {
    
    public static void main(String[] args) {
     
     // non static method object create    
    StaticMethod ob1 = new StaticMethod();
    ob1.Display();
    
    // space print in java programme
        System.out.println();
    
    // Static method don't object create
     StaticMethod.Display2();
    
    
 
        
        
    }
}
