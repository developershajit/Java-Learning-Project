
package file_class;

import java.io.File;

import java.util.Formatter;
import java.util.Scanner;


public class File_Write_Demo {
    
    public static void main(String[] agrs) {
        
 
        String id, name;
        
        try {
            
            Formatter formatter = new Formatter("C:/Users/shajit khan/OneDrive/Desktop/Person/Student.txt");
            
            int num;
            
            Scanner input = new Scanner(System.in);
            System.out.print("How many Student: ");
            num = input.nextInt();
            
            for (int i = 1; i <= num; i++) {
                
                System.out.print("Enter Student id and Name : ");  
                id = input.next();
                name = input.next();
                
                formatter.format("%s %s \r\n",id,name);
                
            }
          
         // formatter object create a file write add in the java programme
 
        formatter.close();
            
        } catch (Exception e) {
            
            System.out.println("Execption Result : "+e);
            
        }
      
        
        
    }
    
}
