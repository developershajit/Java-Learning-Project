
package type_casting;


public class Test2 {
    
    
    public static void main(String[] args) {
        
        
        
      // Anonymous Class in java programming
      
        Person p = new  Person(){
            @Override
            void Display() {
               
                System.out.println("I am test");
                
                super.Display();
                
                System.out.println("Hello, I am Shajit Khan");
                
            }
            
        };
        
        p.Display();
        
               
        
        
    }
    
}
