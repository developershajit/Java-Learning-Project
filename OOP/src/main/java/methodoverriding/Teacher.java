
package methodoverriding;


public class Teacher extends Person{
    
    
    String qualification;
    
    
    // Create Method Overriding DispalyInformation in java programm
    
    
    @Override
    void DisplayInfomation(){
        
        System.out.println("Name : "+name);
        System.out.println("Qualification : "+qualification);
        System.out.println("Age : "+age);
        
        
    }
    
    
}
