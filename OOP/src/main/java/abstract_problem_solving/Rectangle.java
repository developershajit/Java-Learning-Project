
package abstract_problem_solving;


public class Rectangle extends Shape{

    
    
    public Rectangle(double  dim1, double dim2) {
        
        super(dim1, dim2);
    }

    @Override
    void Area() {
        
       double result = dim1 * dim2;
       
        System.out.println("Rectangle Area : "+result);
        
        
    }
    
    
    
    
    
    
    
    

 
}
