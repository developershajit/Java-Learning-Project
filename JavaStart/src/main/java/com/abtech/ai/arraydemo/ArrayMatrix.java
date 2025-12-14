
package com.abtech.ai.arraydemo;

import java.util.Scanner;


public class ArrayMatrix {
    
    public static void main(String[] args) {
        
        
        Scanner input = new Scanner(System.in);
        
        int[][] A = new int[2][3];
        int[][] B = new int[2][3];
        int[][] c = new int[2][3];
        
        System.out.print("Enter a 6 value = ");
        
        // User input A matrix 
        System.out.println("Enter elements for A matrix");
        for (int row = 0; row <2; row++) {
            
            for (int colum = 0; colum <3; colum++) {
                
                System.out.printf("A [%d][%d] = ",row,colum);
                A[row][colum] = input.nextInt();
            }
        
        }
        
        System.out.println("Enter elements for B metrix");
        for (int row = 0; row < 2; row++) {
            
            for (int colum = 0; colum < 3; colum++) {
                System.out.printf("B[%d][%d] = ",row,colum);
                B[row][colum] = input.nextInt();
                
            }
       
        }
   
      // Printing A Mtrix for Array Mtrix
        System.out.println("A = ");
        for (int row = 0; row <2; row++) {
            
            for (int colum = 0; colum <3; colum++) {
                
                System.out.print(" "+A[row][colum]);
            }
            
            System.out.println();
        }
        
        System.out.println();
        
        
        // Printing B Mtrix for Arra Mtrix in java programme
        System.out.println("B = ");
        for (int row = 0; row < 2; row++) {
            
            for (int colum = 0; colum <3; colum++) {
                
                System.out.print(" "+B[row][colum]);
            }
            
            System.out.println();
        }
        
        
        
        // Adding A+B Matrix=========
        System.out.println("A+B = ");
        for (int row = 0; row <2; row++) {
            
            for (int colum = 0; colum <3; colum++) {
                
                c[row][colum] = (A[row][colum]+B[row][colum]);
                System.out.print("\t"+c[row][colum]);
            }
            
            System.out.println();
        }
        
    }
    
}
