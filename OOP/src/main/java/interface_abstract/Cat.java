
package interface_abstract;


public class Cat implements Animal {

    @Override
    public void eat() {
        
        System.out.println("Are you Cat");
        
        double a,b;
        a=10.6;
        b=20;
        double result = a/b;
        
        
        String result2 = String.format("%.2f", result );
        System.out.println("format result: "+result2);
       
    }
    
    
    
}
