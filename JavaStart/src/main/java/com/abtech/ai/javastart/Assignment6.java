
package com.abtech.ai.javastart;

import java.util.Scanner;


public class Assignment6 {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        int digit;
        
        System.out.print("Enter any Number: ");
        digit = input.nextInt();
        
        if (digit==0) {
            
            System.out.println(digit+": zero");
        }else if (digit==1) {
            
            System.out.println(digit+": One");
        }else if (digit==2) {
             
            System.out.println(digit+": Two");
            
        }else if (digit==3) {
            
            System.out.println(digit+": Three");
        } else if (digit==4) {
            
            System.out.println(digit+": Four");
        } else if (digit==5) {
            
            System.out.println(digit+": Five");
        } else if (digit==6) {
            
            System.out.println(digit+": Six");
        } else if (digit==7) {
            
            System.out.println(digit+": Seven");
        } else if (digit==8) {
            
            System.out.println(digit+": Eight");
        } else if (digit==9) {
            
            System.out.println(digit+": Nine");
            
        } else{
            
            System.out.println("Enter value Invalid");
        }
 
        
        
        
    }
    
    
}
