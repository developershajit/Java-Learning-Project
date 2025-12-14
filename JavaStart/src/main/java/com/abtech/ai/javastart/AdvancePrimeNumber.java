
package com.abtech.ai.javastart;

import java.util.Scanner;


public class AdvancePrimeNumber {
    
    public static void main(String[] args) {
        
        Scanner primeinput = new  Scanner(System.in);
        
        int m,n, count=0;
        
        System.out.print("Enter start positive intiger number: ");
        m = primeinput.nextInt();
        
        System.out.print("Enter end positive intiger number: ");
        n = primeinput.nextInt();
        
        if (m==0 || m==1 || n==0 || n==1) {
            
            System.out.println("Invalid Number");
            
        } else{
            
            for (int i =m; i <=n; i++) {
                
                for (int j = 2; j <i; j++) {
                    
                    if (i%j==0) {
                        
                        count++;
                        break;
                    }
                    
                }
                
                 if (count==0) {
                    
                    System.out.println(i+" is Prime number");
                   
                } 
                
                count=0;
                
               
            }
            
             
            
            
            
            
        }
        
        
        
        
    }
    
}
