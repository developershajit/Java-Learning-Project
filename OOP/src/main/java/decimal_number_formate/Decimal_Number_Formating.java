
package decimal_number_formate;

import java.text.DecimalFormat;


public class Decimal_Number_Formating {
    
    public static void main(String[] args) {
        
        
    // Decimal Number Formating in java Programme

    //========================================================================================  
    
    // DecimalFormat using the Class in java programme
        DecimalFormat decimal_formate = new DecimalFormat("0.00");
        
        double x = 2.8383939;
        
        String y = decimal_formate.format(x);
        
        System.out.println(y);
        
        // DecimalFormating using in the String.format Class in java programme
        
        String s = String.format("%.2f", x);
        
        System.out.println("formate 2 system = "+s);
        
        
        
        
    }
    
}
