
package PatternNewDemoPackages;

import java.util.Scanner;


public class PatternNewDemo10 {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        int n;
        
        System.out.print("Enter a n value = ");
        
        n = input.nextInt();
       
        // Smaill Number to Capital Number for loop in Java Programme Start
        for (int row =1; row <=n; row++) {
            
            for (int space =1; space<=n-row; space++) {
                
                System.out.print("  ");
                
            }
            
            for (int colum =1; colum <=row; colum++) {
                
                System.out.print(" "+colum);
            }
            
            System.out.println();
        }
        
        // Small Number to Capital Number for loop in Java Programme end
        
        //====================================================================
        
        // Capital Number to Smaill Number for loop in Java Programme Start
        
        for (int row =n-1; row >=1; row--) {
            
            //Space Printing for loop in Java Programme
            for (int space =1; space <=n-row; space++) {
                
                System.out.print("  ");
                
            }
            
            for (int colum =1; colum <=row; colum++) {
                
                System.out.print(" "+colum);
                
            }
 
            System.out.println();
        }
        
        
        //Capital Number to Smaill Number for loop in Java Programme end
        
        //====================================================================
        
        
        
    }
    
}
