
package PatternNewDemoPackages;

import java.util.Scanner;


public class PiramidPatternDemo {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        int n;
        
        System.out.print("Enter a n value = ");
        n = input.nextInt();
        
        //Piramid Pattern Printing for loop in java programme start
        
        for (int row =1; row <=n; row++) {
            
            for (int space =1; space <=n-row; space++) {
                
                System.out.print(" ");
            }
            
            for (int colum =1; colum <=row; colum++) {
                
                System.out.print("* ");
            }
            
            System.out.println();
        }
        
        // Piramid Pattern Printing for loop in java programme end
        
    }
    
}
