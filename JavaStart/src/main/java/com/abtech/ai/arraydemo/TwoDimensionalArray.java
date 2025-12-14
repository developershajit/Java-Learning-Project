
package com.abtech.ai.arraydemo;

import java.util.Scanner;


public class TwoDimensionalArray {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
       
        
        System.out.print("Please Enter a 6 value = ");
     
        int[][] number = new int[2][3]; // Row*colum = Result.
        
      
         for (int row = 0; row <2; row++) {
            
             for (int colum = 0; colum <3; colum++) {
                 
                 number[row][colum]=input.nextInt();
             }
        }
        
        
        //=================================================
         for (int row = 0; row <2; row++) {
            
             for (int colum = 0; colum < 3; colum++) {
                 
                 System.out.print("  "+number[row][colum]);
             }
             System.out.println();
             
        }
        
        
    }
    
}
