
package abstract_problem_solving;


public abstract class Shape {
    
    double dim1, dim2; 
    
    // shape Class Create a constractor in java programme 

    public Shape(double  dim1, double dim2) {
        
        this.dim1 = dim1;
        this.dim2 = dim2;
    }
    
    // Create a abstract method in java programme 
    
   abstract void Area (); 
    
    
}
