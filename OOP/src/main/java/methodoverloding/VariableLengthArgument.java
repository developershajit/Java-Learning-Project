
package methodoverloding;


public class VariableLengthArgument {
    
    
    // Create a integer type Variable Length Argument Method in java Programme
    
    void add (int ... number){
        
        int sum = 0;
        
        for(int x : number){
            
            sum+=x;
            
        }
        
        System.out.println("Sum = "+sum);
            
    }
    
    // Create a String type Variable Length Argument in java programme
    void add(String ... name){
        
        
        
        for(String n : name) {
            
            System.out.println("Name : "+n);
            
        }
        
    }
    
    
    
    
}
