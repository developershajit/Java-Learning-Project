
package PatternNewDemoPackages;

import java.util.Scanner;


public class PatternNewDemo13 {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        int n;
        // Row*Colum Printing for loop in java programme
        
        System.out.print("Enter a n value = ");
        
        n = input.nextInt();
        
        
        for (int row =1; row <=n; row++) {
            
            for (int colum =1; colum <=row; colum++) {
                
                System.out.print(" "+row*colum);
                
            }
            
            System.out.println();
        }
        
        
    }
    
}
