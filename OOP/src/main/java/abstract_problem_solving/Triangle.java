
package abstract_problem_solving;


public class Triangle extends Shape{

  
    
    // Triangle class Create a Constractor in java programme
    
    Triangle (double base , double hight){
        
        super(base, hight);
     
    }
    
    
    // Create a abstract method in java programme

    @Override
    void Area() {
        
        double result = 0.5*dim1*dim2;
        
        System.out.println("Triangle area : "+result);
        
    }
    
    
    
    
    
}
