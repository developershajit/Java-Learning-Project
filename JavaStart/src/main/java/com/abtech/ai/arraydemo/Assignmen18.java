
package com.abtech.ai.arraydemo;

import java.util.Scanner;


public class Assignmen18 {
    
    
    public static void main(String[] args) {
        
        
        Scanner input = new Scanner(System.in);
        
       int d;
       
        System.out.print("Please Enate a number (1-7): ");
        
        d = input.nextInt();
        
        String[] weekday = {"Monday","Tuesday","Wednesday","Thusday","Friday","Saturday","Sunday"};
        
      for (int i =d; i <= weekday.length; i++) {
            
       if (i==d) {
               
              System.out.println(weekday[i-1]);
           }
      }
        
    }
    
    
    
}
