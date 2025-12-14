
package PatternNewDemoPackages;

import java.util.Scanner;


public class PatternDemo3 {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        int num;
        System.out.print("Enter any digit: ");
        
        num = input.nextInt();
        
        
        for (int row =1; row <=num; row++) {
            
            for(int col=1; col<=row; col++){
                
                if (col%2==0) {
                    
                    System.out.print(" "+0);
                    
                } else System.out.print(" "+1);
                
            }
            
            System.out.println();
            
        }
        
    }
    
}
