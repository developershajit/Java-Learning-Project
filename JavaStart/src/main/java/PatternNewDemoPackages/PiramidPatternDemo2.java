
package PatternNewDemoPackages;

import java.util.Scanner;


public class PiramidPatternDemo2 {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        int n;
        
        System.out.println("Enter a n value = ");
        n = input.nextInt();
        
        // Small number to Capital number Pyramid for loop in java programme start
        
        for (int row =1; row <=n; row++) {
            
            for (int space =1; space <=n-row; space++) {
                
                System.out.print(" ");
            }
            
            for (int colum =1; colum <=row; colum++) {
                
                System.out.print(" "+colum);
            }
            
            System.out.println();
        }
        
        // Small number to Capital number Pyramid for loop in java programme end
        
        //===============================================================================
        
        
         
        // Capital number to Small number Pyramid for loop in java programme start
        
        for (int row =n-1; row >=1; row--) {
            
            for (int space =1; space <=n-row; space++) {
                
                System.out.print(" ");
            }
            
            for (int colum =1; colum <=row; colum++) {
                
                System.out.print(" "+colum);
            }
            
            System.out.println();
        }
        
        // Capital number to Small number Pyramid for loop in java programme end
        
        
        
    }
    
    
}
