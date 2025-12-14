
package PatternNewDemoPackages;

import java.util.Scanner;


public class PatternNewDemo3 {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        int n;
        
        System.out.print("Enter n value = ");
        n = input.nextInt();
        
        
        for (int row =1; row <=n; row++) {
            
            for (int colum =1; colum <=row; colum++) {
                
                System.out.printf("%c ",colum+64);
                
            }
            
            System.out.println();
        }
        
        // First For Loop end
        
        //=================================================
        
        
           for (int row =n-1; row>=1; row--) {
            
            for (int colum = 1; colum <=row; colum++) {
                
                System.out.printf("%c ",colum+64);
                
            }
            
            System.out.println();
        }
        
        
        
    }
    
}
