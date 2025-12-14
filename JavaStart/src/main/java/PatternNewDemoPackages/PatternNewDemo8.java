
package PatternNewDemoPackages;


import java.util.Scanner;


public class PatternNewDemo8 {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        int n;
        
        System.out.print("Enter a n value = ");
        n = input.nextInt();
        
        for (int row =n; row >=1; row--) {
            
            // Space Printing for loop in Java Programme
            for (int space=1; space<=n-row; space++){
                
                System.out.print("  ");
            }
            
            
            for (int colum =1; colum <=row; colum++) {
                
                
                System.out.print(" "+colum);
                
            }
            
            System.out.println();
            
            
        }
        
    }
    
}
