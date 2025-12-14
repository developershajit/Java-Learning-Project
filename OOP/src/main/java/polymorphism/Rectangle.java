
package polymorphism;


public class Rectangle extends Shape {
    
    double height, weidth;
    
    // Create a parameterlized Constructor in java Programme

    public Rectangle(double height, double weidth) {
        
        this.height = height;
        this.weidth = weidth;
        
    }
    
    
    // Create a return type area method in java programme
    @Override
    double area(){
        
        double areaResult;
        
        areaResult = height * weidth;
        
        return areaResult;
        
    }
    
    
    
    
}
