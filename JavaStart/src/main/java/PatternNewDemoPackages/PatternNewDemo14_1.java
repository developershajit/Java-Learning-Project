
package PatternNewDemoPackages;

import java.util.Scanner;


public class PatternNewDemo14_1 {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        int n;
        
        System.out.print("Enter a n value = ");
        n = input.nextInt();
        
        
        
        //Pattern Colum Printing for loop in java programmme
        
        for (int row =1; row <=n; row++) {
            
            
            for (int space =1; space <=n-row; space++) {
                
                System.out.print("  ");
            }
            
            for (int colum =1; colum <=2*row-1; colum++) {
                
                System.out.print(" "+colum);
            }
         
            System.out.println();
        }
        
        
        
    }
    
}
