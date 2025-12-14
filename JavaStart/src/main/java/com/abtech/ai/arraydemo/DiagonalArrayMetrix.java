
package com.abtech.ai.arraydemo;

import java.util.Scanner;


public class DiagonalArrayMetrix {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        int A[][] = new int[3][3];
        int diagonalsum=0,uppertrianglesum=0,lowertrianglesum=0;
        
        System.out.println("Please Enter a Nine value ");
        
        // A Matrix User Input for loop in java programme
        for (int row = 0; row <3; row++) {
            
            for (int colum = 0; colum <3; colum++) {
                
                System.out.printf("[%d][%d] = ",row,colum);
                A[row][colum] = input.nextInt();
            }
            
        }
        
        // A Matrix Printing for loop in java programme
        for (int row = 0; row <3; row++) {
            
            for (int colum = 0; colum <3; colum++) {
                
                if (row==colum) {
                    
                    diagonalsum += A[row][colum];
                    
                } else if (row<colum) {
                    
                    uppertrianglesum+= A[row][colum];
                    
                } else if (row>colum) {
                    
                     lowertrianglesum+= A[row][colum];
                }

                    
                   
                
                
            }
            
        }
        
        System.out.println("Diagonal A Metrix Elements: "+diagonalsum);
        System.out.println("Upper Triangle A Metrix Elements: "+uppertrianglesum);
        System.out.println("Lower Triangle A Metrix Elements: "+lowertrianglesum);
        
        
        
        
    }
  
}
