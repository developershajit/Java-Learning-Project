
package PatternNewDemoPackages;

import java.util.Scanner;


public class PatternNewDemo6 {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        int n;
        
        System.out.print("Enter a n value = ");
        n = input.nextInt();
        
        
        // For Loop in row Code here ===================
        
        for (int row = 1; row <=n; row++) {
            
            // For Loop in Space Printing in Java Programme===============
            
            for (int space =1; space <=n-row; space++) {
                
                System.out.print("  ");
            }
            
            // For Loop in Colum Printing in Java Programme ===================
            
            for (int colum =1; colum <=row; colum++) {
                
                System.out.printf("%c ",colum+64);
            }
            
            System.out.println();
        }
        
    }
    
}
