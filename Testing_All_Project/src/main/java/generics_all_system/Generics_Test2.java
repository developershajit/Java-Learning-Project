
package generics_all_system;


public class Generics_Test2 {
    
    public static void main(String[] args){
        
        
        
        
     // Crate a Student Class Object in Java Programme
  
     // ===========================================================================================================================
  
     Student<Integer,String> s1 = new Student<>(101,"Shajit Khan"); // refence variable object create 
    
     s1.DisplayInformation();
     
     //==================================================================================================================================
    
     new Student<>(102,"Anisul Islam Sir").DisplayInformation(); // Anonymous Object <>- dimondhad name 
        
        
     // ==============================================================================================================================
        
     Student<Integer,String> s2 = new Student<>(103,"Jubayer Hossain Sir"); // refence variable object create and Calling Generics return type method
     System.out.println("ID : "+s2.getID()); 
     System.out.println("\fName : "+s2.getName());
     
     //==================================================================++++++++++++++++++++++++++++++++===============================================
     
     // All Anonymous Object Crate and Initlization Generics Dimondhad 
     
     new Student<>(104,"Mehedi Miha").DisplayInformation(); // Anonymous Object <>- dimondhad name 
     new Student<>(105,"Akash Miha").DisplayInformation();// Anonymous Object <>- dimondhad name 
     new Student<>(106,"Tauqif Bhuiyan").DisplayInformation();// Anonymous Object <>- dimondhad name 
     new Student<>(107,"Rupok Saha").DisplayInformation();// Anonymous Object <>- dimondhad name 
     new Student<>(108,"Abir Hossain").DisplayInformation();// Anonymous Object <>- dimondhad name 
     new Student<>(109,"Sanvir Ahmed").DisplayInformation();// Anonymous Object <>- dimondhad name 
         
        
        
        
        
        
        
        
    }
    
}
