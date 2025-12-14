
package methodoverriding;


public class B extends A{
    
    // hiding A class int x =10;
    
    int x = 15;
    
   // Create a Override Method in java Programme
    
    @Override
    void Display(){
        System.out.println("X value for A calss : "+super.x);
        System.out.println("X valve for B Class : "+x);
        super.Display();
        System.out.println("Inside of B class "); 
        System.out.println("Android App Developmetn");
    }
    
  
}
