
package PatternNewDemoPackages;

import java.util.Scanner;


public class RectanglePatternDemo1 {
    
    public static void main(String[] args) {
        
       Scanner input = new Scanner(System.in);
        
        int n;
        
        System.out.print("Enter a n value = ");
        n = input.nextInt();
        
        // Rectangle Pattern Printing for loop in java programme Start
        for (int row =1; row <=n; row++) {
            
            for (int colum =1; colum <=n; colum++) {
                
                if (row==1 || row== n || colum==1 || colum== n) {
                    
                    System.out.print(" "+colum);
                    
                } else System.out.print("  ");
                
                
            }
            
            System.out.println();
        }
        
        
        
    }
    
}
