
package com.abtech.ai.javastart;

import java.util.Scanner;


public class Assignment11 {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        int factorial,mutification=1;
        
        System.out.print("Enter any degit: ");
        factorial = input.nextInt();
        
        for (int i = 1; i <=factorial; i++) {
            
            mutification*=i ;
            
            System.out.println("Factorial: "+mutification);
            
        }
        
    }
    
}
