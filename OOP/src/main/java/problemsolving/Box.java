
package problemsolving;


public class Box {
    
    // Instance variable Create in java programme
    double hight , widght,depth;// Instance variable

    
    
    // Create a Box Constuctor in java programme
    public Box(double h, double w, double d) {
        
         hight = h;
         widght = w;
        depth = d;
        
    }
    
    // Create a Method Displayvol in java programme
    
    void  Displayvol(){
        
      double vol;
      vol = hight*widght*depth;
        System.out.println("Volume is : "+vol);
        
        
    }
    
    
    
    
    
    
    
    
}
