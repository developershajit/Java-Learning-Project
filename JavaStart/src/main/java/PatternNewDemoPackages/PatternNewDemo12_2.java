
package PatternNewDemoPackages;

import java.util.Scanner;


public class PatternNewDemo12_2 {
    
       public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        int n;
        
        System.out.print("Enter a n value = ");
        n = input.nextInt();
        
        // Row value Colum Value Equal Equal for loop printing in java programmme
        
        for (int row =1; row <=n; row++) {
            
            
            for (int colum =1; colum <=n; colum++) {
                
                System.out.printf("%c ",colum+64);
                
            }
            
            System.out.println();
            
        }
        
        
        }
    
}
