
package file_class;

import java.io.File;
import java.util.Scanner;

public class File_Read_Demo {
    
    public static void main(String[] args){
        
        
        
   // Using the file read in the java programme    
      
        try {
            File file = new File("C:/Users/shajit khan/OneDrive/Desktop/Person/student.txt");
            
            Scanner dataread = new Scanner(file);
            
            while (dataread.hasNext()) {     
                
                String id = dataread.next();
                String name = dataread.next();
                
                System.out.println("ID : "+id+" Name : "+name);
                
            }
            
            dataread.close();
            
            
        } catch (Exception e) {
            
            System.out.println("Execption Result : "+e);
        }
   
     
        
    }
    
    
}
