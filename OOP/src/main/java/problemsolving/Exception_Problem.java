
package problemsolving;

import java.util.InputMismatchException;
import java.util.Scanner;


public class Exception_Problem {
    
    
    public static void main(String[] args) {
        
        
        
        
        int   i=1 ;
        
       
        
        // Exception Handaling problem solveing in java Programming
        
              while (i<=3) {  
            
       
                
               try {
            
            
        Scanner input = new Scanner(System.in);
      
        int num1, num2 ;
        
        System.out.print("Enter a First Number : ");
        
      num1 = input.nextInt();
        
        System.out.print("Enter a Secound Number : ");
        
        num2 = input.nextInt();
        
            // Num1 and Num2 Divied in java programming 
           int result =  num1/num2;
            
            System.out.println("Result : "+num1+"/"+num2+" = "+result);
            
          
            
        } catch (Exception e) {
            
            System.out.println("Exception Result : "+e );
            
            System.out.println("You must enter Integer.Please try again");
            
        
       } 
               
                  System.out.println();
               
               
                 
               
               
            // while loop stoping Increment i  
            i++;
               
         
        }
              
              
              System.out.println("Last in Java Programming");
              
              System.out.println("Second System Problem solveing");
              
              System.out.println("   ");
              
              
              
     //=================================================================================================
     
     // New Programming in java Programme do while loop Second Problem solveing
     
     //==================================================================================================
     
     
     int count = 1;
     
     
        do {  
            
            try {
                
                
                        Scanner input = new Scanner(System.in);
            
            System.out.print("Please enter a number 1 : ");
            int num1 = input.nextInt();
            
            System.out.print("Please enter a number 2 : ");
            int num2 = input.nextInt();
            
            int result = num1/num2;
                System.out.println("Result : "+num1+"/"+num2+" = "+result);
                
                count=2;
           
            } catch (Exception e) {
                
                System.out.println("Exception Result : "+e);
             
            }
            
    
            
        } while (count==1);
              
              
    
      
     

        
        
    }
    
}
