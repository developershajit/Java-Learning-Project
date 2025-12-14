
package PatternNewDemoPackages;

import java.util.Scanner;


public class PatternNewDemo11 {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        
        int n;
        
        System.out.print("Enter a n value = ");
        n = input.nextInt();
        
        
       // Smaill number to Capital number equal Alphabet for loop in java programme Start
       
        for (int row =1; row <=n; row++) {
           
            //space printing for loop in java programme
            for (int space =1; space<=n-row; space++) {
                
                System.out.print("  ");
                
            }
            
            for (int colum =1; colum <=row; colum++) {
                
                
                System.out.printf("%c ",colum+64);
                
            }
            
            System.out.println();
            
            
        }
        
        // Smaill number to Capital number Alphabet for loop in java programme end
        
        //===============================================================================
        
        // Capital number to Smaill number Alphabet for loop in java programme Start
    
        for (int row =n-1; row >=1; row--) {
            
           // Space printing for loop in java programme // Shajit Khan Programmer 
           
            for (int space =1; space <=n-row; space++) {
                
                System.out.print("  ");
            }
            
            for (int colum =1; colum <=row; colum++) {
                
                System.out.printf("%c ",colum+64);
                
            }
            
            System.out.println();
            
        }
        
        // Capital number to Smaill number Alphabet for loop in java programme // Shajit Khan
        
        
        
        
    }
    
}
