
package collection_framwork_all_java_project;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;


public class Java_Project_1 {
    
    public static void main(String[] agrs){
        
        
  // Created Student ArrayList in the Java Project 
  
        List<Student> list = new ArrayList();
        System.out.println("Student ArrayList");
        list.add(new Student("Shajit Khan",1001));
        list.add(new Student("Monju Hossen",1002));
        list.add(new Student("Mehedi Hossain",1003));
        list.add(new Student("Sanvir Miha",1004));
        list.add(new Student("Tauqif Bhuiyan",1005));
        list.add(new Student("Sezan Khan",1006));
        list.add(new Student("Sharif Khan",1007));
        print(list);
    
       

   
     
    } // End the Main Method in Java Programming
    
    
private static void print(Iterable iterable ){
    
    
     // Created Iterator method using a printing in the java programme
   
        Iterator it = iterable.iterator();
        
      // Printing the Using while loop in the java programme
      
        while (it.hasNext()) {
            
        Object p = it.next();
            
            System.out.println(p);
         
        }
        
      System.out.println("=============_THE_END_==================");
        
     
     
     
 }
    
    
    
}
