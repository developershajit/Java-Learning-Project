


package overloding_constructor;


public class Teacher {
    
    
    String Name, Gendre;
  
    int Phone, Age;

     Teacher() {
         
         System.err.println("NO Value");
         
    }
     
     
     Teacher (String name, String gender, int phone){
         
         Name = name;
         Gendre = gender;
         Phone = phone;
     
     }
     
     Teacher (String name, String gender, int phone, int age) {
         
         Name = name;
         Gendre = gender;
         Phone = phone;
         Age = age;
         
         
     }
     
     
     
     void Displayinformation (){
         
            System.err.println("Name : "+Name);
            System.err.println("Gender : "+Gendre);
            System.err.println("Phone : "+Phone);
            System.err.println("Age : "+Age);
            System.err.println("\n");
         
     }
    
    
   
    
    
    
    
    
    
    
    
    
    
}
