
package com.abtech.ai.javastart;

import java.util.Scanner;


public class ReverseOfNumber {
    
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        
        int sum=0, num, temp,reminder;
        
        
        System.out.print("Enter any Digit: ");
        
        num = scanner.nextInt();
        temp = num;
        
        while (temp!=0) {  
            
           reminder = temp%10;
           
          sum= sum*10+reminder;
          
          temp/=10;
            
        }
        
        System.out.println("Reverse of number: "+sum);
        
    }
    
}
