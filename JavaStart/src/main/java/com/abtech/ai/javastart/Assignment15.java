
package com.abtech.ai.javastart;

import java.util.Scanner;


public class Assignment15 {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        int m, n, sum=0, reminder, count=0, temp;
        
        System.out.print("Start Number: ");
        
        m = input.nextInt();
        
        System.out.print("End Number: ");
        
        n = input.nextInt();
                
         for (int i =m; i <=n; i++) {
             
             temp=i;
             
             while (temp!=0) {   
                 
                 reminder = temp%10;
                 
                 sum = sum+reminder*reminder*reminder;
                 
                 temp/=10;
                 
             }
             
             if (sum==i) {
                 
                 System.out.print(" "+i);
                 count++;
                 
             } 
            
            sum=0;
        }
       
        
         System.out.println();
         
         System.out.println("Total Armstrong Number: "+m+" to "+n+" is = "+count);
         
    }
    
}
