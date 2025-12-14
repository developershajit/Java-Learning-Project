
package com.abtech.ai.javastart;

import java.util.Scanner;


public class Assignment4 {
    
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        int phoneprice = 1800; // 1800 euros
        int numberofinstallment, installmentpermonth;
        
        System.out.print("Number of Installment : ");
        
        numberofinstallment = input.nextInt();
        
        installmentpermonth = phoneprice/numberofinstallment;
        
        System.out.println("Monthly Installment Ammount : "+installmentpermonth+" euros");
        
        
        
        
    }
    
    
  
}
