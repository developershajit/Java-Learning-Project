
package statickeyword;




public class StaticBlock {
    
    
    // static variable not a initialization
    
   static String name;

   static String gender;
   String position;
    
    // Create a Static block in java programme
   
   static {
       
       name = "Shajit Khan";
       gender = "Male";
     
   }
   
   // Create a Static Method in java programme
 public static void Display(){
       
       System.out.println("Name : "+name);
       System.out.println("Gender : "+gender);
   }
 
 
 
    
     
}
