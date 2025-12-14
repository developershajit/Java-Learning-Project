
package oopwraperpackages;

import java.time.format.DecimalStyle;

public class NumberConversionDemo {
    
    public static void main(String[] args) {
        
        
        // Binary convert to Decimal number 
        String binary = "1010";
        Integer decimal =  Integer.parseInt(binary, 2);
        System.out.println("Binary to Decimal Number : "+decimal);
        
        // Octal convert to Decimal Number 
        String octal = "574";
        Integer decimal2 = Integer.parseInt(octal, 8);
        System.out.println("Octal to Decimal Number : "+decimal2);
        
        //Hexadecimal convert to Decimal Number
        String hexadecimal = "A";
        Integer decimal3 = Integer.parseInt(hexadecimal, 16);
        System.out.println("Hexadecimal to Decimal Number : "+decimal3);
        
        
       
        
        
        
        
    }
}
