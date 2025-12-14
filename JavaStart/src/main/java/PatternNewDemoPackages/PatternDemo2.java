
package PatternNewDemoPackages;

import java.util.Scanner;


public class PatternDemo2 {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        int n,row, col;
        
        System.out.print("Enter any digit: ");
        n = input.nextInt();
        
        for(row=1; row<=n; row++) {
            
            for (col = 1; col <=row; col++) {
                
                System.out.print(" "+row);
                
            }
            
            System.out.println();
            
            
        }
        
        
        
    }
    
}
