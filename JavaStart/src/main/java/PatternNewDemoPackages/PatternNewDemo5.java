
package PatternNewDemoPackages;

import java.util.Scanner;


public class PatternNewDemo5 {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        
        int n;
        
        System.out.print("Enter n value = ");
        
        n = input.nextInt();
        
        
        for (int row =1; row<=n; row++) {
            
            // printing space condition For Loop in Java Programme=============
            
            for (int colum =1; colum <=n-row; colum++) {
                
                System.out.print("  ");
            }
            
                 for (int colum = 1; colum <=row; colum++) {
                     
                     System.out.print(" "+colum);
                
            }
          
            
            
            System.out.println();
            
        }
        
        
        
    }
    
}
