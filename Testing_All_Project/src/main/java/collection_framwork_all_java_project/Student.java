
package collection_framwork_all_java_project;

public class Student {

    static String Department_name = "Electrical" ;
    String name;
    int id;
   
   
// Created Consturctor Student_Create Class in the Java programme
    
   public Student(String name, int id) {
     
       this.name = name;
       this.id = id;
       
    }
   
   

  // Object class method in java programming all class supper most class object class    
   
    @Override
  public String toString(){
       
  
        return "Name : "+ this.name+" ID: "+this.id+" Department : "+Department_name;
  
   }
    
    
    
}
