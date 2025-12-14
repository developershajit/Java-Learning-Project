
package com.abtech.ai.javastart;

import java.util.Scanner;


public class VowelConsonant {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        char vowel;
        
        System.out.print("Enter any Letter: ");
        vowel = input.next().charAt(0);
        
        if (vowel=='a'|| vowel=='A') {
            
            System.out.println("Vowel: "+vowel);
            
        }else if (vowel== 'e' || vowel== 'E') {
            
            System.out.println("Vowel: "+vowel);
            
        }  else if (vowel== 'i' || vowel== 'I') {
             
            System.out.println("Vowel: "+vowel);
            
        } else if (vowel== 'o' || vowel== 'O') {
            
            System.out.println("Vowel: "+vowel);
            
        } else if (vowel== 'u' || vowel== 'U') {
            
            System.out.println("Vowel: "+vowel);
        } else {
            
            System.out.println("consonant");
        }
        
        
    }
}
