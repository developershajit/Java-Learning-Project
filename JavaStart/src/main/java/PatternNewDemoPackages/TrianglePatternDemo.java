
package PatternNewDemoPackages;

import java.util.Scanner;


public class TrianglePatternDemo {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        int n;
        
        System.out.print("Enter a n value = ");
        n = input.nextInt();
        
        // Triangle Pattern Printing for loop in java Programme
        
        for (int row =1; row <=n; row++) {
            
            for (int colum =1; colum <=n; colum++) {
                
                if (row==n || colum==1 || row==colum) {
                    
                    System.out.print("*");
                    
                } else System.out.print(" ");
          
            }
            
             System.out.println();
        }
        
        
        
    }
    
}
