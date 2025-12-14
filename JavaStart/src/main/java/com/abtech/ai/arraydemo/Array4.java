
package com.abtech.ai.arraydemo;


public class Array4 {
    
    public static void main(String[] args) {
        
        int[][] number = new int[4][];
        int a=0;
        
        number[0] = new int[1];
        number[1] = new int[2];
        number[2] = new int[3];
        number[3] = new int[4];
        
        for (int row = 0; row <4; row++) {
            
            for (int colum = 0; colum <row+1; colum++) {
                
                number[row][colum] = a;
                
                a++;
            }
        }
        
        // printing Array row initlaization for loop in java programme
        for (int row = 0; row < 4; row++) {
            
            for (int colum = 0; colum <row+1; colum++) {
                
                System.out.print(" "+number[row][colum]);
            }
            System.out.println();
        }
        
        
        
    }
    
}
