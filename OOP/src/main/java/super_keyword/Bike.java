
package super_keyword;


public class Bike extends Car{
    
    int tyer;

    public Bike(String color, double weight, int gear, int tyer) {
        
        super(color, weight, gear);
       this.tyer = tyer;
    }
    
    
    // Create a Bike attribute Method in java programme
    @Override
    void attribute(){
        
        super.attribute();
        System.out.println("Tyer : "+tyer);
        
    }
    
    
    
    
    
    
}
