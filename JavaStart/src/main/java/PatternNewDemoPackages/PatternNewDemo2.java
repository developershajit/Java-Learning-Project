
package PatternNewDemoPackages;

import java.util.Scanner;


public class PatternNewDemo2 {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        int n;
        
        System.out.print("Enter n value = ");
        n = input.nextInt();
        
        // Pattern Row Print Nasted For Loop in Java Code Start ======================
        
        
        for(int row=1; row<=n; row++) {
            
            for (int colum =1; colum <=row; colum++) {
                
                System.out.print(row+" ");
            }
            
            System.out.println();
        }
        
        
         for(int row=n-1; row>=1; row--) {
            
            for (int colum =1; colum <=row; colum++) {
                
                System.out.print(row+" ");
            }
            
            System.out.println();
        }
        
        
        
    }
    
}
