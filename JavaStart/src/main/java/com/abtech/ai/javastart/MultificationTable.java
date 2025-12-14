
package com.abtech.ai.javastart;

import java.util.Scanner;


public class MultificationTable {
    
    public static void main(String[] args) {
        int num ,mulTable;
        
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter any Number: ");
        num = input.nextInt();
        
        for (int i =1; i <=10; i++) {
            
            mulTable=i*num;
            
            System.out.println(num+ " = "+num+"x"+i+" = "+mulTable);
            
        }
        
        
        
        
    }
    
}
