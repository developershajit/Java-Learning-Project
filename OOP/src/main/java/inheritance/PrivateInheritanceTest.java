
package inheritance;


public class PrivateInheritanceTest {
    
    public static void main(String[] args) {
        
        
        Teacher_Private t1 = new Teacher_Private();
        
        // Object call SetMethod in java programme
        t1.setName("Shajit Khan");
        t1.setAge(24);
        t1.setQualification("Electrical Engineer");
        
        
        // Object call getMethod in java programme
      t1.DisplayInformation();
      
      // Object call SetMethod in java Programme
      t1.SetInformation("Jubayer Hossain", "Enterprenur", 31);
      
      // Create a Space in new Line in java Programm
        System.out.println();
      
      
      // Object call getMethod in java Programme
      t1.DisplayInformation();
      
      
      
      
      
    }
    
    
}
