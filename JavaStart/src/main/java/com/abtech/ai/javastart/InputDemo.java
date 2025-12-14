
package com.abtech.ai.javastart;

import java.util.Scanner;


public class InputDemo {
    
    public static void main(String[] arg){
        
        Scanner input = new Scanner(System.in);
        
        int a,b,sum;
        String name;
        
        
        System.out.print("Please enter the number : ");
        a = input.nextInt();
       
        
        System.out.print("Please enter anther number : ");
        b = input.nextInt();
        
       double sum1 = (double) a/b;
        System.out.printf("Number Addtion = %.2f\n",sum1);
        
      
        System.out.print("Please enter the Name : ");
        name = input.next();
        System.out.println("Name = "+name);
          
     
        
    }
    
    
}
