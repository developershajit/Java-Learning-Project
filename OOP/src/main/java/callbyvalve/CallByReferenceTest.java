
package callbyvalve;


public class CallByReferenceTest {
    
    public static void main(String[] args){
        
        
        CallByReferenceDemo r1 = new  CallByReferenceDemo();
        
       // r1.name = "Shajit Khan";
       
       r1.age = 10;
        
        System.out.println("Age : "+r1.age);
        
        r1.change(r1);
        
        System.out.println("Age: "+r1.age);
      
       
                
        
        
    }
}
