
package com.abtech.ai.javastart;

import java.util.Scanner;


public class ArmtrongNumberDemo {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        int num, temp, reminder, sum=0;
        
        System.out.print("Enter any digit: ");
        num = input.nextInt();
        
        temp = num;
        
        while (temp!=0) {            
            
            reminder = temp%10;
            
            sum = sum + reminder*reminder*reminder;
            
            temp/=10;
        }
        
        if (num==sum) {
            
            System.out.println("is a armtrong number: "+sum);
            
        } else System.out.println("Not a armtrong number: "+sum);
        
        
    }
    
}
