
package com.abtech.ai.javastart;

import java.util.Scanner;


public class PrimeNumberDemo {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        int num,count=0;
        
       System.out.print("Enter Intiger Positve number: ");
       
       num = input.nextInt();
       
        if (num==0 || num==1) {
            
            System.out.println("Ivalid Number");
            
        }else{
            
             for (int i = 2; i<num/2; i++) {
            
            if (num%i==0) {
                
                count++;
              System.out.println(i);
                break;
            } 
               System.out.println(i);
        }
        
        if (count==0) {
            
            System.out.println(num+" = is a Prime Number");
            
       } else System.out.println(num+" = Not a Prime Number");
                
       
            
        }
       
       
        
        
        
        
    }
    
}
