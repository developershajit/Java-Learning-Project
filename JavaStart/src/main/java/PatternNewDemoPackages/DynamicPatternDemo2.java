
package PatternNewDemoPackages;

import java.util.Scanner;


public class DynamicPatternDemo2 {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        int n;
        
        System.out.print("Enter a n value = ");
        n = input.nextInt();
        
        // Dynamic Pattern Small number to Capital number for loop in java programme start
        for (int row =1; row <=n; row++) {
            
            // Space Printing for loop in java programme \\ Shajit Khan
            for (int space =1; space <=n-row; space++) {
                
                System.out.print("  ");
            }
            
            for (int colum =1; colum <=row; colum++) {
                
                System.out.print(" "+colum);
            }
            
            // Colum=Row Printing for loop in java programme
            for (int col =row-1; col >=1; col--) {
                
                System.out.print(" "+col);
            }
            
            System.out.println();
        }
        
        // Dynamic Pattern Small number to Capital number for loop in java programme end
        
        // =================================================================================
        //==================================================================================
        
             // Dynamic Pattern Capital number to Small number for loop in java programme start
        for (int row =n-1; row >=1; row--) {
            
            // Space Printing for loop in java programme \\ Shajit Khan
            for (int space =1; space <=n-row; space++) {
                
                System.out.print("  ");
            }
            
            for (int colum =1; colum <=row; colum++) {
                
                System.out.print(" "+colum);
            }
            
            // Colum=Row Printing for loop in java programme
            for (int col =row-1; col >=1; col--) {
                
                System.out.print(" "+col);
            }
            
            System.out.println();
        }
        
        // Dynamic Pattern Capital number to Small number for loop in java programme end
        
        
    }
    
    
}
