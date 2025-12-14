
package encapsulation;

public class PersonTest {
    
    public static void main(String[] args) {
        
        // Create a Encapsulation Object in java Programme
        
        Person per = new Person();
        
        // set Name Method call in java programme
        per.setName("Jubayer Hossain");
        // getName call in java programmme
        System.out.println("Name : "+per.getName());
        
        //===================================================
        
        // Set Age Method call in java Programme
       per.setAge(31);
       
       //  get Age Method call in java Programme
        System.out.println("Age : "+per.getAge());
        
        //================================================
        
        // set Work Method call in java Programme
        per.setWork("Porgrammer In Bongo Academy");
        
        // get Work Method call in java Programme
        System.out.println("Your Work : "+per.getWork());
         
        
    }
    
}
