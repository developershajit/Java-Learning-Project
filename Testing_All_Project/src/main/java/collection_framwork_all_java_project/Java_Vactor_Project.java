
package collection_framwork_all_java_project;

import java.util.Iterator;
import java.util.List;
import java.util.Vector;


public class Java_Vactor_Project {
    
    public static void main(String[] args){
        
        
  // Create a Vactor List in Java Programme
  
        List<Student> vector = new Vector();
        
            System.out.println("Student VactorList");
        vector.add(new Student("Shajit Khan",10011));
        vector.add(new Student("Monju Hossen",10022));
        vector.add(new Student("Mehedi Hossain",10033));
        vector.add(new Student("Sanvir Miha",10044));
        vector.add(new Student("Tauqif Bhuiyan",10055));
        vector.add(new Student("Sezan Khan",10066));
        vector.add(new Student("Sharif Khan",10077));
        print(vector);
        
  
        
        
     // created ech loop in java programme
     
//     for(Object ob : vector){
//         
//       System.out.println(ob);  
//     }
     
     
  
        
        
        
        
    } // End The Main Method in Java Programme
    
    
  // Created Interator Printing a Iterable perameter in Java programme
    
    static void print(Iterable iterable){
        
        
        // Created Iterator Class in Java Programme
  
        Iterator iterator = iterable.iterator();
        
        while (iterator.hasNext()) {    
            
            Object object = iterator.next();
            
            System.out.println(object);
            
        }
        
        
        System.out.println("===============_THE_END_=======================");
        
     
    }
    
    
    
    
    
}
