
package com.abtech.ai.javastart;

import java.util.Scanner;


public class Assignment16 {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
    
    String username,name="shajit";
    int password,pass=1234;
    
        System.out.print("Enter UserName: ");
        username = input.next();
        
        System.out.print("Enter Password: ");
        password = input.nextInt();
        
        int i =1;
        while (i<2) {

            if (username.equals(name)&& password==pass) {
                
                System.out.println("Welcome to the system");
                
            } else System.out.println("UserName/Password incorrect.Pleasw try again");
           
            i++;
        }
       
        
        
    }
    
  
}
