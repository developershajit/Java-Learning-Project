
package com.abtech.ai.oop;


public class Teacher3 {
    
    String name, gender;
    int age;

    // Perameterzide Constuctor Special Type Method in java programme
     Teacher3(String n,String g, int a) {
         
         name = n;
         gender = g;
         age = a;
       
    }
     
     // By Default Consturctor Special Type Method in java programme

   public Teacher3() {
        
       System.out.println("Android App Developmetn");
        
    }   
   
   void  DisplayInformation (){
       
        System.out.println("Name : "+name);
        System.out.println("Gender : "+gender);
        System.out.println("Age : "+age);
       
   }
     
    
    
    
    
}
