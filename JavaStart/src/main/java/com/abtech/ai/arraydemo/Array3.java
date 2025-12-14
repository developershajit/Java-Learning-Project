
package com.abtech.ai.arraydemo;

public class Array3 {
    
    public static void main(String[] args) {
        
        int a=0;
        
        int[][] number  =  new int[4][5];
        
        // Assaining value 2d array for loop in java programme 
        for (int row = 0; row <4; row++) {
         
            for (int colum = 0; colum <5; colum++) {
                
                 number[row][colum] = a;
                 
                System.out.print(" "+number[row][colum]);
                
                a++;
                
            }
            
            System.out.println();
            
        }
        
        
    }
}
