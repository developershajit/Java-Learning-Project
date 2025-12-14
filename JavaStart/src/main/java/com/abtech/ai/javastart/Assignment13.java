
package com.abtech.ai.javastart;

import java.util.Scanner;


public class Assignment13 {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        int first=0,second=1,n,fibo;
        
        System.out.print("Which fibonacci number you want to see?: ");
        n= input.nextInt();
        
         // Fibonacci Code Here in Java Programming
            int i=3;
        
           while (i<=n) {        
            
            fibo = first+second;
            
            if (i==n) {
                
                System.out.println("Fibonacci (n) = "+fibo);
           }
            
            first= second;
            second=fibo;
            
            i++;
          
        }
        
        
    }
    
}
