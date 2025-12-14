
package list_all_item;

import java.util.LinkedList;


public class Student_List_Demo {
    
    public static void main (String[] agrs){
        
    // Create a Student LinkedList in the java programming 
    
        LinkedList<Student> list = new LinkedList<>();
        
        
        // Student Create in the java programming 
        
        Student s1 = new Student(101, "Shajit Khan");
        Student s2 = new Student(102, "Monju Hossen");
        Student s3 = new Student(103, "Mehedi Miha");
        Student s4 = new Student(104, "Tauqif Bhuiyan");
        Student s5 = new Student(105, "Akash Miha");
        
        
        // Adding a Student in the LinkedList in java Programming
        
        list.add(s1);
        list.add(s2);
        list.add(s3);
        list.add(s4);
        list.add(s5);
        
        
        // Using For each loop in java programming 
        
        for(Student s : list){
            
            System.out.println("ID : "+s.id+"  "+"Student Name : "+s.name+"  "+"Class Name : "+Student.className);
            
            
        }
        
       

    
        
    }
    
}
