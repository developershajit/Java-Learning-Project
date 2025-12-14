
package PatternNewDemoPackages;

import java.util.Scanner;


public class PatternNewDemo16 {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        int n;
        
        System.out.println("Enter a n value = ");
        n= input.nextInt();
        
        
        // Smaill number to Capital number for loop in java programme start
        
        for (int row =1; row <=n; row++) {
            
            for (int space =1; space <=n-row; space++) {
                
                System.out.print("  ");
            }
            
            for (int colum =1; colum <=2*row-1; colum++) {
                
                System.out.print(" "+colum);
            }
            
            System.out.println();
            
        }
        // Smaill number to Capital number for loop in java programme end
        
       //================================================================
       
       // Capital number to Smaill number for loop in java programme Start
       
        for (int row =n-1; row >=1; row--) {
            
            // Space Printing for loop in java programme\\ Shajit khan 
            for (int space =1; space <=n-row; space++) {
                
                System.out.print("  ");
            }
            
            for (int colum =1; colum <=2*row-1; colum++) {
                
                System.out.print(" "+colum);
            }
            
            System.out.println();
            
        }
        
        // Capital number to Smaill number for loop in java programme end
       
    }
    
}
