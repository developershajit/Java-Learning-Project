
package PatternNewDemoPackages;

import java.util.Scanner;


public class FloyedTrianglePatternDemo {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        int n,count=0;
        
        System.out.print("Enter a n value = ");
        
        n = input.nextInt();
        
        for (int row =1; row <=n; row++) {
            
            for (int colum =1; colum <=row; colum++) {
                
                System.out.print(" "+ ++count);
            }
            
             System.out.println();
        }
        
        
    }
    
}
