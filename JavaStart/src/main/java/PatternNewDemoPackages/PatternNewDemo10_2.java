
package PatternNewDemoPackages;

import java.util.Scanner;

public class PatternNewDemo10_2 {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        int n;
        
        System.out.print("Enter a n value = ");
        n = input.nextInt();
        
        // Smaill Number to Capital Number for loop in Java Programme Start
        
        for (int row =1; row <=n; row++) {
            
            // space printing for loop in java programme
            for (int space =1; space <=n-row; space++) {
                
                System.out.print("  ");
            }
            
            for (int colum =1; colum <=row; colum++) {
                
                System.out.print(" "+row);
                
            }
            
            System.out.println();
            
        }
        // smaill number to capital number for loop in java programme end
        
        //===============================================================
        
        // Capital number to smaill number for loop in java programme Start
        
        for (int row =n-1; row >=1; row--) {
            
            //space printing for loop in java programme
            for (int space =1; space <=n-row; space++) {
                
                System.out.print("  ");
            }
            
            
            for (int colum =1; colum <=row; colum++) {
                
                System.out.print(" "+row);
                
            }
            
            System.out.println();
            
        }
        
        // Capital number to smaill number for loop in java programme end
        
        
        
        
        
        
        
    }
    
}
