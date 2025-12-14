
package server_networking_programming;

import java.util.logging.Level;
import java.util.logging.Logger;


public class Printer_Demo {
    
 void printAssingment(Person_Demo person){
        
        System.out.println(person.name+": Printing Started......");
        
        for (int i = 1; i <=person.pages; i++) {
            
            System.out.println(person.name+"---> printed pages# "+i);
            
            try {
                Thread.sleep(500);
                
            } catch (InterruptedException ex) {
               
                ex.printStackTrace();
            }
            
        }
        
        System.out.println(person.name+": Printing Ended.......\n");
        
        
        
    }
    
    
}
