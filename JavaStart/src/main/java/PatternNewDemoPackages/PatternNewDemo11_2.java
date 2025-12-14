
package PatternNewDemoPackages;

import java.util.Scanner;


public class PatternNewDemo11_2 {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        int n;
        
        System.out.print("Enter a n value = ");
        n = input.nextInt();
        
        // Smaill number to Capital number: Row Printing Alphabet for loop in java programme Start
        for (int row =1; row <=n; row++) {
            
            // Space Printing for loop in java programme\\ Shajit Khan = Programmer
            for (int space =1; space <=n-row; space++) {
                
                System.out.print("  ");
            }
            
            for (int colum =1; colum <=row; colum++) {
                
                System.out.printf("%c ",row+64);
            }
            
            System.out.println();
        }
        
        // Smaill number to Capital number: Printing Row for loop in java programme end
        
        //====================================================================================
        
        // Capital number to Smaill number: Printing Row for loop in java programme Start
        
        for (int row =n-1; row >=1 ; row--) {
         
            // space printing for loop in java programme \\ shajit Khan = Programmer
            for (int space =1; space <=n-row; space++) {
                
                System.out.print("  ");
                
            }
            
            for (int colum =1; colum <=row; colum++) {
                
                System.out.printf("%c ",row+64);
                
            }
            
            
            System.out.println();
            
        }
        
        // Capital number to Smaill number : Printing Row Alphabet for loop in java programme
 
       
        
        
    }
    
}
