
package PatternNewDemoPackages;

import java.util.Scanner;


public class PatternDemo6 {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        int number;
        
        System.out.print("Enter any digit: ");
        
        number = input.nextInt();
        
        for (int row = 1; row <=number; row++) {
            
            for (int colum = 1; colum <=row; colum++) {
                
                System.out.printf("%c ",row+64);
                
            }
            
            System.out.println();
            
        }
        
    }
    
}
