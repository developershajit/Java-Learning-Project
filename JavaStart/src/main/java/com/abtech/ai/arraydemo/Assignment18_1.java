
package com.abtech.ai.arraydemo;

import java.util.Scanner;


public class Assignment18_1 {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        int d;
        
        System.out.print("Please Enter a Number (1-7): ");
        d = input.nextInt();
         
        String[] weekdays = {"Monday","Tuesday","Wednesday","Thusday","Friday","Starday","Sunday"};
        
        
        for(String day : weekdays) {
            
            System.out.println(weekdays[d-1]);
            break;
        }
        
    }
    
}
