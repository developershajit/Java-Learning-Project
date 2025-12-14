
package com.abtech.ai.arraydemo;

import java.util.Scanner;


public class ArrayEnachLoop {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
      double[] number = new double[5];
        System.out.print("Enter a 3 value = ");
        
        number[0] = input.nextDouble();
        number[1] = input.nextDouble();
        number[2] = input.nextDouble();
        
        
        // Each Loop only Array jonno useable ok?
        
        double len = number.length;
        double sum=0;
        
        System.out.println("Array Lenght is = "+len);
        
        // Start now Each for loop use in java Programme
        for (double a : number) {
          System.out.println("Number is = "+a);
            
            sum=sum+a;
        
        }
        
        System.out.println("Sum = "+sum);
        
        
        
       
        
     
       
        
        
    }
    
}
