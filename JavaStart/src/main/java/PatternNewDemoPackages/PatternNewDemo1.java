
package PatternNewDemoPackages;

import java.util.Scanner;


public class PatternNewDemo1 {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
       
        // Pattern Colum Print for Loop in Java Start================
        
        int number;
        
        System.out.print("Enter Number = ");
        
        number = input.nextInt();
        
        
        for(int row=1; row<=number; row++){
            
            for (int colum = 1; colum <=row; colum++) {
                
                System.out.print(colum+" ");
            }
            System.out.println();
        }
        
        
        for (int row =number-1; row>=1; row--) {
            
            for (int colum = 1; colum <=row; colum++) {
                
                System.out.print(colum+" ");
                
            }
            
            System.out.println();
            
        }
        
        // Pattern Colum Print For Loop in Java Code end ==========================
        
    }
    
}
