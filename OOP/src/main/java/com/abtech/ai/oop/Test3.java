
package com.abtech.ai.oop;


public class Test3 {
    
    public static void main(String[] args) {
        
        
        Teacher3 teacher1 = new Teacher3("Shajit Khan","Male",23);
        teacher1.DisplayInformation();
         
        
        // Constuctor no valve assign in primitive data type default valve dekhabe
        Teacher3  teacher2 = new Teacher3();
          teacher2.DisplayInformation();
          
        
    }
    
}
