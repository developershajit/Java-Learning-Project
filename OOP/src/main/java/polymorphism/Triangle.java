
package polymorphism;


public class Triangle extends Shape {
    
    
    double base, height;
    
// Create a parameterlized Constructor in java Programme

    public Triangle(double base, double height) {
        
        this.base = base;
        this.height = height;
        
    }
    
 // Create a return type are method in java programme
    @Override
    double area(){
        
       double areaResult;
       
       areaResult = base * height;
       
       return areaResult;
        
    }

    
    
    
    
    
}
