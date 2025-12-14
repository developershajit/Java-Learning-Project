
package this_keyword;

public class Person {
    
    
    String name, gender, haircolor;
    int age;

    
    // Create a First two parameterlize Constructor in java Programme
    public Person(String name, String gender) {
        
        this.name = name;
        this.gender = gender;
        
    }
    
 // Create a Second Three parameterlize Constructor in java Programme

    public Person(String name, String gender, String haircolor) {
        
        this(name, gender);
        this.haircolor = haircolor;
        
    }
    
    // Create a Four parameterlize Constructor in java Programme

    public Person(String name, String gender, String haircolor, int age) {
        
        this(name, gender, haircolor);
        this.age = age;
    }
    
    
    
    // Create a Display Printing Method in java Programme Start

   void  Display(){
     System.out.println("Name : "+name);
       System.out.println("Gender : "+gender);
       System.out.println("HairColor : "+haircolor);
       System.out.println("Age : "+age);
       
   }
   
   // Create a Display Printing Method in java Programme End
   
   
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}
