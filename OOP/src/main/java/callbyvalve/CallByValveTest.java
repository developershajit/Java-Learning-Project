
package callbyvalve;


public class CallByValveTest {
    
    
    public static void main(String[] args) {
        
        
        CallByValveDemo ob = new CallByValveDemo();
        
        int x = 10;
        
        System.out.println("X = "+x);
        
        
        // call by valve passing / pass by valve passing on primitive type
        // not changing Actual parameter valv Object the call method 
        ob.change(x);
        System.out.println("x = "+x);
        
    }
    
}
