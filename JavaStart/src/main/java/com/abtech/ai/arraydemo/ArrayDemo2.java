package com.abtech.ai.arraydemo;

import java.util.Scanner;

public class ArrayDemo2 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double[] num = new double[6];
        double sum = 0;

        System.out.print("Please enter a 6 value : ");

        for (int i = 0; i < num.length; i++) {

            num[i] = input.nextDouble();
        }
        //==================================================

        for (int i = 0; i < num.length; i++) {

            sum += num[i];

        }
        
        double max = num[0];
        double min = num[0];
         
        
        for (int i =1; i <num.length; i++) {
            
            if (max<num[i]) {
                
               max = num[i];
            }
            
        }
        
        for (int i = 1; i <num.length; i++) {
            
            
            if (min>num[i]) {
                
                min = num[i];
            }
        }
        
        
       
         System.out.println("Mximum Number: "+max);
         System.out.println("Mnimum Number: "+min);
         

        double avg = sum / num.length;
        
         System.out.println("This is a sum : " + sum);

        System.out.println("The average number : " + avg);

    }

}
