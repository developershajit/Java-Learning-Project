
package com.abtech.ai.javastart;

import java.util.Scanner;


public class PalindromeNumber {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        
        int sum=0, num, temp, reminder;
        
        System.out.print("Enter any Digit: ");
        num = input.nextInt();
        
        temp=num;
        
        while (temp!=0) {

           reminder= temp%10; 
           
           sum =sum*10+reminder;
           
             temp= temp/10;
          
        }
        
        if (sum==num) {
            
            System.out.println("is a Palindrome number");
            
        } else System.out.println("Not a Palindrome number");
        
        
        
    }
}
