
package tostring_method;


public class Person {
    
    
    String name;
    int age;

    public Person(String name, int age) {
        
        this.name = name;
        this.age = age;
        
    }
    
    
    // Object Class create a toString method in java programme
    
    public String toString(){
        
        return "Name : "+name+"\nAge : "+age;
        
        
    }
    
    
}
