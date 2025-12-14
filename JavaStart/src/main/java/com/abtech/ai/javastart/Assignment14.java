
package com.abtech.ai.javastart;

import java.util.Scanner;


public class Assignment14 {
    
    public static void main(String[] args) {
        
     Scanner input = new Scanner(System.in);
     
     int sum=0, m,n,count=0,reminder, temp;
     
        System.out.print("Start Number: ");
        m = input.nextInt();
        
        System.out.print("End Number: ");
        n = input.nextInt();
        
        for (int i = m; i <=n; i++) {
            
            temp=i;
            
            while (temp!=0) {  
                
                reminder = temp%10;
                
                sum = sum*10+reminder;
                
                temp/=10;
                
              }
            
            if (i==sum) {
                
                System.out.print(sum+" ");
                
                count++;
                
            }
            
            sum=0;
            
        }
        
        System.out.println();
        System.out.println("Total Palindrome number: "+m+" to "+n+" is = "+count);
        
    }
    
}
