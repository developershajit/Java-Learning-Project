
package abstract_problem_solving;


public class Circal extends Shape{

    
    // Circal Class Create a Constractor in java programme
    
    public Circal(double r) {
        
        super(r, r);
    }

  
    // Create a abstract method in java programme

    @Override
    void Area() {
        
        double result = Math.PI *dim1 * dim2;
        
        System.out.printf("Circle Area :%.2f ",result);
        
        System.out.println();
        
       
           }
    
    
    
    
    
    
    
    
}
