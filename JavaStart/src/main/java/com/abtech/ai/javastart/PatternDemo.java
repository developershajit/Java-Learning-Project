
package com.abtech.ai.javastart;

import java.util.Scanner;


public class PatternDemo {
    
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        int number;
        
        System.out.print("Enter any digit: ");
        number = input.nextInt();
        
        
        for (int row =number; row >=1; row--) {
            
            for (int coulam =0; coulam <=row; coulam++) {
                
                System.out.print(" "+coulam);
                
            }
            
            
            System.out.println();
        }
    
        
    }
    
}
