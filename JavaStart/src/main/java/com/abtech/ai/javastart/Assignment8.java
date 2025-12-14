
package com.abtech.ai.javastart;

import java.util.Scanner;


public class Assignment8 {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        char question1,question2;
        
        System.out.print("Have you completed your masters? Y/N: ");
        question1 = input.next().charAt(0);
        System.out.print("Are you fulent in English? Y/N: ");
        question2 = input.next().charAt(0);
        
        if (question1=='Y' && question2=='Y' || question1=='y' && question2=='y'|| question1=='Y' && question2=='y' || question1=='y' && question2=='Y' ) {
            
            System.out.println("Has passed masters and also have fulent English in skill than");
            
        } else{
            
            System.out.println("Sorry.you are not eligible to for the job interview");
        }
        
       
    }
    
}
