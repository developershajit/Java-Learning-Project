


package com.abtech.ai.basicjava;

/**
 *
 * @author shajit khan
 */
public class Teacher {
    
    String Name, Gender;
    long Phone;
    
   
   Teacher(){
        
        System.err.println("NO Value");
    }


  Teacher(String name,String gender, int phone) {
       
       Name = name;
       Gender = gender;
       Phone = phone;
    
    }

    
    
    
    
  
    public void DisplayInformation(){
        
        
         System.err.println("Name: "+Name);
         System.err.println("Gender: "+Gender);
          System.err.println("Phone: "+Phone);
          System.err.println("\n");
        
    }
    
   
    
}
