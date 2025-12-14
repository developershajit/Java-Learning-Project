
package com.abtech.ai.javastart;

import java.util.Scanner;


public class SumOfDigit {
    
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        
        int num, temp, sum=0;
        
        System.out.print("Enter positive Intiger number: ");
        num = scanner.nextInt();
        temp=num;
        
        
        while (temp!=0) {
            
             int reminder = temp%10;
             
             sum+=reminder;
             
              temp/=10;
          
        }
        
        System.out.println("sum of digit = "+sum);
        
    }
    
}
