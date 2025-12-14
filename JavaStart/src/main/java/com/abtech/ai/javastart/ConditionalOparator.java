
package com.abtech.ai.javastart;

import java.util.Scanner;


public class ConditionalOparator {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        // Conditional Oparator Used form In Java Programming In Apache Netbens===========================
        
        int num1, num2,check;
        
        System.out.print("Enter a Number: ");
        num1 = input.nextInt();
        
        System.out.print("Enter any Number: ");
        num2 = input.nextInt();
        
       check = (num1>num2)? num1: num2;
        
        System.out.println("Large Number: "+check);
        
        
        
    }
    
}
