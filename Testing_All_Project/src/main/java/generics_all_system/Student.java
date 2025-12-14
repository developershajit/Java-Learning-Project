
package generics_all_system;

// Dual Type Generics Class in Java Programme 

public class Student<I,N> {
    
    I id;
    N name;

    // Create a Student Constructor in Java Programme
    public Student(I id, N name) {
        this.id = id;
        this.name = name;
    }
    
  // Create a getID Generics return type Method in java Programme
    
   I getID(){
      
    return  id;
      
  }  
   
   // Create a getName Generics return type Method in Java Programme
   
   N getName(){
       
       
       return name;
   }
   
   
 // Create a DisplayInformation Method only printing in java programme
   
   void DisplayInformation(){
       
       System.out.println("ID : "+id+"\n\fName : "+name);
       
       
   }
    
    
    
}
