
package oopwraperpackages;


public class AllNumberConversionDemo {
    
    public static void main(String[] args) {
        
        // Binary to octal convert number
        String binary = "1010";
        int decimal = Integer.parseInt(binary, 2);
        System.out.println("b to d = "+decimal);
        
        // Decimal to octal number in java programme
        String octal = Integer.toOctalString(decimal);
        System.out.println(" deci to octal =  "+octal);
        
        //
        String octal1 = "3647"; 
        
        // any digit to decimal = decimal to any digit number print
        int deci = Integer.parseInt(octal, 8);
        System.out.println("oc to deci : "+deci);
        String bina = Integer.toBinaryString(deci);
        System.out.println("Dce to bina : "+bina);
        String hex = Integer.toHexString(deci);
        System.out.println("deci to hex : "+hex);
        
        
      
        
    }

   
}
