
package PatternNewDemoPackages;

import java.util.Scanner;


public class PatternNewDemo7 {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        int n;
        
        System.out.print("Enter a n valure = ");
        
        n = input.nextInt();
        
        for (int row =1; row <=n; row++) {
            
            // Printing in For Loop in Java Programme 
            for (int space =1; space <=n-row; space++) {
                
                System.out.print(" ");
            }
            
            for (int colum = 1; colum <=row; colum++) {
                
                System.out.printf("%c ",row+64);
                
            }
            
            System.out.println();
        }
        
        
    }
    
}
