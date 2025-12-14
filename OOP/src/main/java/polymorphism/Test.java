
package polymorphism;


public class Test {
    
    public static void main(String[] args) {
        
        Person p = new Person();
        Teacher t = new Teacher();
        Student s = new Student();
        
        // Printing a all object calling to class
        
        p.Display();
        t.Display();
        s.Display();
        
        
     // New Line Space create in java programme
        System.out.println();
        
        
  // Polymorphism Dinamically Object calling Method Print in java Programme
  
  //========================================================================
  
   // sub title polymorphism Dinamically print in java programme
        System.out.println("Polymorphism Dinamically");
  
  //Person Class Variable Object Calling the Person Class
        p = new Person();
        p.Display();
 
  
  // Person class Variable Object calling the Teacher Class
       p = new Teacher();
        p.Display();
        
   // Person Class Variable Object calling the Student Calss
        p = new Student();
        p.Display();
        
        
        
    }
    
}
