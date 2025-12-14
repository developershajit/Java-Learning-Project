
package com.abtech.ai.arraydemo;

import java.util.Scanner;


public class ArrayDemo1 {
 
    public static void main(String[] args) {
    
        
        Scanner input = new Scanner(System.in);
        
         String[] name  =  new String[4];
         //=================================
         int[] number  =  new int[5];
      
     
        System.out.print("Enter a Name1 : ");
        name[0] = input.nextLine();
        
       System.out.print("Enter a Name2 : ");
       name[1] = input.nextLine();
       
        System.out.print("Enter a Name3 : ");
        name[2] = input.nextLine();
        
       System.out.print("Enter a Name4 : ");
        name[3] = input.nextLine();
        
        // Down Intiger value user input=================
        
        System.out.print("Please enter a intiger value : ");
        number[0] = input.nextInt();
        
        System.out.print("Please enter a intiger value : ");
        number[1] = input.nextInt();
        
        System.out.print("Please enter a intiger value : ");
        number[2] = input.nextInt();
        
        System.out.print("Please enter a intiger value : ");
        number[3] = input.nextInt();
        
        System.out.print("Please enter a intiger value : ");
        number[4] = input.nextInt();
        

      int sum = number[0]+number[1]+number[2]+number[3]+number[4];
          
          System.out.println("Sum = "+sum);

       System.out.println(name[0]+"\n"+name[1]+"\n"+name[2]+"\n"+name[3] );
       
        int len = name.length;
        
        System.out.println("Name Lenght = "+len);
           
        int n = name[1].length();
        
        System.out.println("Name Lenght : "+n);
        
  
        
    }
    
}
     


