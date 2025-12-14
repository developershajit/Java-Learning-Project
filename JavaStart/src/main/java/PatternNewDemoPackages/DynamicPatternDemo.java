
package PatternNewDemoPackages;

import java.util.Scanner;


public class DynamicPatternDemo {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        int n;
        
        System.out.print("Enter a n value = ");
        n = input.nextInt();
        
      // Dynamic Pattern Printing for loop in java programme Start
      
        for (int row =1; row <=n; row++) {
            
            //space Printing for loop in java programme \\ Shajit Khan 
            for (int space =1; space <=n-row; space++) {
                
                System.out.print("  ");
            }
            
            for (int colum =1; colum <=row; colum++) {
                
                System.out.print(" "+row);
              
            }
            
            for (int col =row-1; col >=1; col--) {
                
                System.out.print(" "+row);
            }
            
           
            System.out.println();
        }
        
        // Dynamic Pattern Printig for loop in java programme end
        
       
       
     
      
        
       
    }
    
}
