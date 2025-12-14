
package com.abtech.ai.javastart;

import java.util.Scanner;


public class Assignment12 {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        int m, n;
        System.out.print("Enter start number: ");
        m = input.nextInt();
        
        System.out.print("Enter end number: ");
        n = input.nextInt();
        
        int sum=0;
        
       for(int i=m; i<=n; i++){
           
           if (i%2==1) {
               
                sum+=i;
                
               
               
           }
           
         
       }
        
        System.out.println("sum of odd number: "+sum);
 
}
    
    
}

