
package final_keyword;

 public class University {
    
    
   final String UNIVERSITY_NAME = "Duet";// final Variable in java Programme
    
   final int FEE ; // blank final Variable in java Programme
   
   static final int TUSON_FEE; // static blank final Variable in java Programme
   
   
   // Create a Constructor blank final Variable Initlization in java Programme

    public University() {
        this.FEE = 5000;
    }
    
    
 // Create a Static block in Static Variable Initlization in java Programme
    
    static {
        
        TUSON_FEE = 15000;
    }
   
    // Create a Method all statment Display in java Programme
    
   final void DisplayInformation () {
        
        System.out.println("University Name : "+UNIVERSITY_NAME);
        System.out.println("Fee : "+FEE);
        System.out.println("Tuson Fee : "+TUSON_FEE);
    }
   
    
    
    
    
}
