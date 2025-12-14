
package PatternNewDemoPackages;

import java.util.Scanner;


public class PatternNewDemo14_3 {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        
        int n;
        
        System.out.print("Enter a n value = ");
        n = input.nextInt();
        
        // Alphabet Colum printing for loop in java programme
        
        for (int row =1; row <=n; row++) {
            
            //Space printing for loop in java programme
            for (int space = 1; space <=n-row; space++) {
                
                System.out.print("  ");
            }
            
            for (int colum =1; colum <=2*row-1; colum++) {
                
                System.out.printf("%c ",colum+64);
            }
            
            System.out.println();
            
        }
        
    }
    
}
