
package functional_interface;


public class Functional_Interface_Test {
    
    public static void main(String[] agrs){
        
      // Anonymous Class created Functional_Interface_Demo in the Java Programme
      
        Functional_Interface_Demo functional_Interface_Demo = new Functional_Interface_Demo() {
            @Override
            public void Calculate(int a, int b) {
                
                int x = a+b;
                System.out.println(x);
                
            }
        };
        
        
        functional_Interface_Demo.Calculate(10, 30);
        
        
        
        
        
        
    }
    
}
    

