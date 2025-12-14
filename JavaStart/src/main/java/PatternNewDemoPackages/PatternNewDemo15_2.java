/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PatternNewDemoPackages;

import java.util.Scanner;

/**
 *
 * @author shajit khan
 */
public class PatternNewDemo15_2 {
    
    public static void main(String[] args) {
        
            Scanner input = new Scanner(System.in);
        
        int n;
        
        System.out.print("Enter a n value = ");
        n = input.nextInt();
        
        for (int row =n; row >=1; row--) {
            
            for (int space =1; space <=n-row; space++) {
                
                System.out.print("  ");
                
            }
            
            for (int colum =1; colum <=2*row-1; colum++) {
                
                System.out.printf("%c ",colum+64);
                
            }
            
            System.out.println();
            
        }
        
        
    }
    
}
