
package com.abtech.ai.javastart;

import java.util.Scanner;


public class SwitchCaseDemo {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        int digit;
        
        System.out.print("Enter a Digit Option Language Selected the digit below 10: ");
        digit = input.nextInt();
        
        switch (digit) {
            case 1:
                System.out.println("Selected Language Bengali");
                break;
                
                case 2:
                    System.out.println("Selected Language Hindi");
                break;
                
                case 3:
                    System.out.println("Selected Language Urdu");
                break;
                
                case 4:
                    System.out.println("Selected Language English");
                break;
                
                case 5:
                    System.out.println("Selected Language Arabic");
                break;
                
                case 6:
                    System.out.println("Selected Language chaina");
                break;
                
                 case 7:
                     System.out.println("Selected Language Japan");
                break;
               
                case 8:
                    System.out.println("Selected Language Couriya");
                break;
                
            default:
                System.out.println("Digit no match");
        }
        
    }
    
}
