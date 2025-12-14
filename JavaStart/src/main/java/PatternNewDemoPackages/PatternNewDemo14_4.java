
package PatternNewDemoPackages;

import java.util.Scanner;


public class PatternNewDemo14_4 {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        int n;
        
        System.out.print("Enter a n value = ");
        n = input.nextInt();
        
        // Alphabet Row priting for loop in java Programme
        
        for (int row =1; row <=n; row++) {
            
            for (int space =1; space <=n-row; space++) {
                
                System.out.print("  ");
            }
            
            for (int colum =1; colum <=2*row-1; colum++) {
                
                System.out.printf("%c ",row+64);
            }
            
            System.out.println();
        }
        
        
    }
    
}
