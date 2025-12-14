
package inheritance;


public class Teacher_Private extends Person_Private{
    
    
    private String qualification;

    public String getQualification() {
        return qualification;
    }

    public void setQualification(String qualification) {
        this.qualification = qualification;
    }
    
    
    
    // Create a all statment set Method 
    void SetInformation(String name, String quali, int  age){
        
        setName(name);
        setQualification(quali);
        setAge(age);
        
        
    }
    
   
    // Create a all print method displayInformation
    
    void  DisplayInformation(){
        
        System.out.println("Name : "+getName());
        System.out.println("Age : "+getAge());
        System.out.println("Qualification : "+getQualification());
    }
    
    
    
}
