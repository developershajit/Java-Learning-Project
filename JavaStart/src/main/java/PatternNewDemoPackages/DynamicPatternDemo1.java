
package PatternNewDemoPackages;

import java.util.Scanner;


public class DynamicPatternDemo1 {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        int n;
        
        System.out.print("Enter a n value = ");
        n = input.nextInt();
        
        
        // Dynamic Pattern printing for loop in java programme 
        for (int row =n; row >=1; row--) {
            
            // Space Printing for loop in java programme\\ Shajit Khan
            for (int space =1; space <=n-row; space++) {
                
                System.out.print("  ");
            }
            for (int colum =1; colum <=row; colum++) {
                
                System.out.print(" "+colum);
            }
            
            for (int col = row-1; col >=1; col--) {
                
                System.out.print(" "+col);
            }
            
            System.out.println();
            
        }
        
    }
    
}
