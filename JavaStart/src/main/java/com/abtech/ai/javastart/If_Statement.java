
package com.abtech.ai.javastart;

import java.util.Scanner;


public class If_Statement {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        int voterage;
        
        System.out.print("Enter Your Age: ");
        voterage = input.nextInt();
        
        if (voterage>=18) {
            
            System.out.println("Valid Voter");
            
        }else{
            
            System.out.println("Invalid Voter");
        }
       
        
        
    }
    
}
