
package static_keyword;


public class Student {


    String Name;
    int Id;
    
    static String University = "Duit";
// Constructor Create in Java Programming================
    
    public Student(String name, int id) {
        
        Name = name;
        Id = id;
    }
    
    
    
    
    
    void DisplayInformation(){
        
          System.out.println("Name : "+Name);
          System.out.println("Id : "+Id);
          System.out.println("University : "+University);
          System.out.println("\n");
        
        
        
    }
    
}
