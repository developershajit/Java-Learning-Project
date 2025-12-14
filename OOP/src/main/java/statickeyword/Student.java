
package statickeyword;


public class Student {
    
   String name;
    int id;
   static String universityName = "DUET";

    public Student(String n, int i) {
        
        name = n;
        id = i;
    }
    
    
    // Non Return type method create in java programme
      void DisplayInformation(){
        
          System.out.println("Name : "+name);
          System.out.println("Student ID : "+id);
          System.out.println("University Name: "+universityName);
        
    }
   
   
   
   
    
}
