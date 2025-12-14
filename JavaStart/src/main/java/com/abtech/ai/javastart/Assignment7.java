
package com.abtech.ai.javastart;

import java.util.Scanner;


public class Assignment7 {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        char userin;
        
        System.out.print("Do you love Java: ");
        userin = input.next().charAt(0);
        
        if (userin=='Y' || userin=='y') {
             
            System.out.println("You are a Java lover");
        } else if (userin=='N' || userin=='n'){
            
            System.out.println("You are not a Java lover");
        }else{
            
            System.out.println("Not a Incurret Letter");
        }
        
        
    }
    
}
