
package PatternNewDemoPackages;

import java.util.Scanner;


public class PatternDemo5 {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        int number;
        
        System.out.print("Enter any Pattern5 digit: ");
        
        number = input.nextInt();
        
        
        for (int row = 1; row <=number; row++) {
            
            for (int colum = 1; colum <=row; colum++) {
                
                
                System.out.printf("%c ",colum+96);
                
             
            }
            
            System.out.println();
        }
        
    }
    
}
