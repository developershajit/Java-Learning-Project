
package PatternNewDemoPackages;

import java.util.Scanner;


public class PatternNewDemo12_3 {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        int n;
        
        System.out.print("Enter a n value = ");
        n = input.nextInt();
        
        for (int row =1; row <=n; row++) {
            
            for (int colum =1; colum <=n; colum++) {
                
                System.out.printf("%c ",row+64);
                
            }
            
            System.out.println();
        }
        
    }
    
}
