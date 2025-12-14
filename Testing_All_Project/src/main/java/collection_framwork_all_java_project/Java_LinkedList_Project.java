
package collection_framwork_all_java_project;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;


public class Java_LinkedList_Project {
    
    public static void main(String[] args){
    
            
   // Created a LinkedList in the java programme
   
        List<Student> linkedList = new LinkedList<>();  
        
   // Created Object Student_Create Class in Java Programme
   
//    Student student_1 = new Student("Arman Bhuiyan", 101);
//    Student student_2 = new Student("Akash Miha", 102);
//    Student student_3 = new Student("Monju Hossen", 103);
//    Student student_4 = new Student("Mehedi Miha", 104);
//    Student student_5 = new Student("Tauqif Bhuiyan", 105);
//    Student student_6 = new Student("Ropuk Saha", 106);
        
  
     // Created Anonymous Object valve assing in java programme
      
        linkedList.add(new Student("Shajit Khan", 101));
        linkedList.add(new Student("Akash Miha", 102));
        linkedList.add(new Student("Monju Hossen", 103));
        linkedList.add(new Student("Mehedi", 104));
        linkedList.add(new Student("Tauqif Bhuiyan", 105));
        linkedList.add(new Student("Ropuk Saha", 106));
        print(linkedList);
     
        
           
        
        
        
  // Printing a ech for loop in Java programme
//  
//       for(Student st : linkedList){
//           
//           System.out.println("Name : "+"\""+st.name+"\""+" ID : "+st.id+" Department : "+Student.Department_name);
//           
//           
//       }

   
        
    } // End the Main Method in Java Programme
    
// Created Iterator Printing Method perameter Iterable in the Java Programme

static void print(Iterable iterable){
    
      Iterator iterator = iterable.iterator();
        
        while (iterator.hasNext()) {     
            
            Object s = iterator.next();
            
            System.out.println(s);
            
            
        }
        
        
        System.out.println("============_THE_END_======================");
    
}
    
    
    
    
    
    
}
