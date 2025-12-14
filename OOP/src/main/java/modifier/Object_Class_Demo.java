
package modifier;


public class Object_Class_Demo {
    
    
    public static void main(String[] args) {
        
        
        
       System.out.println(new test("Shajit Khan ",24).getName());
        
    // Down all Printing if and else statemetn in the Java programme   

//        System.out.println(new test("a",1).set(22));
//        System.out.println(new test("b",2).set(20));
//        System.out.println(new test("c",3).set(24));
//        System.out.println(new test("d",4).set(26));

    // Down all switch statment printin sysetm in java programme

         new test("a", 0).set(20);
         new test("a", 0).set(22);
         new test("a", 0).set(24);
         new test("a", 0).set(26);

        

 
         
        
    } // manin method end in the java programme
    
    
    
  
} // Object_Class_Demo end in the java programme



// Created New test class in java programme


class test{
    
 String name;
 int age;

    public test(String name, int age) {
        
        this.name = name;
        this.age = age;
    }
 
    
 
 // Created Object Method set return type in java programme

Object set( int age){ 
    
//    if (age == 20) {
//        
//        return "Hello World"; //String return
//        
//    } else if (age == 22) {
//        
//        return 120; // Integer return
//        
//    } else if (age == 24) {
//        
//        return 130.5f; // Floting retun;
//        
//    } else return 140.56; // Double return

// switch statemetn created in java programme 

    switch (age) {
        
        case 20 -> System.out.println("Hello World"); // String print
        
        case 22 -> System.out.println(120); // Integer print
         
         case 24 -> System.out.println(130.5f); // floatin print
           
        default -> System.out.println(140.56); // double print
            
          
      
            
    }
    
  
 return 0;
        

}

    
// Created Object getName Method return type in java programme

Object getName(){
    
//    System.out.println(name);  
//    System.out.println(age);  
    
    return name+age;
   
    
}    


}

