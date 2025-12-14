
package methodoverloding;


public class VariableLengthArgumentTest {
    
    public static void main(String[] args){
        
        
        VariableLengthArgument num = new VariableLengthArgument();
        
        num.add(10, 20,30);
        
        num.add(30,40,50,60);
        
        num.add(38,38,49,498,04,49,489);
        
        // String type Variable Length Argument in java Programme
        num.add("Shajit Khan","Jubayer Hossain","Anisul Islam");
        
        num.add("Androi", "java", "Database");
        
    }
    
    
    
}
