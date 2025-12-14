
package PatternNewDemoPackages;

import java.util.Scanner;


public class MultificationPatternDemo {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        int n;
        
        System.out.println("Enter a n value = ");
        n = input.nextInt();
        
        
        for (int row =1; row <=n; row++) {
            
            for (int colum =1; colum <=n; colum++) {
                
                if (row==colum || row+colum==n+1) {
                    
                    System.out.print("*");
                    
                } else System.out.print(" ");
                
                
            }
            
            System.out.println();
        }
        
    }
    
}
