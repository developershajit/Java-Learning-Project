
package com.abtech.ai.javastart;

import java.util.Scanner;


public class FibonacciDemo {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        int fristfibo=0, secondfibo=1, fibo,userin;
        
        System.out.print("How many number : ");
        
        userin = input.nextInt();
        
      
        System.out.print(fristfibo+" "+secondfibo);
        
        for (int i =3; i <=userin; i++) {
            
              fibo = fristfibo+secondfibo;
              
             System.out.print(" "+fibo);
        
            
            fristfibo=secondfibo;
            secondfibo=fibo;
            
            
            
        }
        
        
    }
    
}
