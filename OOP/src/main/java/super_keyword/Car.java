
package super_keyword;


public class Car extends Vehicle{
    
    int gear;
    
    // Create a Car Constructor in java Programme

    public Car(String c, double w, int gear) {
       
        super(c, w);
        this.gear = gear;
        
    }
    
      // Create a attribute Method in java Programme
    @Override
    void  attribute(){
        
       super.attribute();
        System.out.println("Gear : "+gear);
        
    }
    
    
    
    
}
