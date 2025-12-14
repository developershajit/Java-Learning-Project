


package overloding_constructor;

import java.util.Scanner;


public class Test {
       
  
    public static void main(String[] args) {
        
        int a,b,sum;
        String name,people;
        
    
       Scanner input = new Scanner(System.in);
       
        System.err.println("Enter a number : ");
        
        a = input.nextInt();
        
        System.err.println("Enter another number : ");
        
        b = input.nextInt();
        
        sum = a+b;
        
        System.err.println("Sum : "+sum+"\n");
        
   
        System.out.println("Enter a Name : ");
        
        name = input.next();
        
        System.out.println("Enter a People : "+"\n");
        
        people = input.next();
   
        
       
       
        
        
        Teacher teacher1 = new Teacher();
        teacher1.Displayinformation();
        
        
        Teacher teacher2 = new Teacher("Shajit Khan","Male",1516512565);
        teacher2.Displayinformation();
        
        
        Teacher teacher3 = new Teacher("Lima Akhter","Female",1516512565,20);
        teacher3.Displayinformation();
        
        
        
        
    }
    
}
