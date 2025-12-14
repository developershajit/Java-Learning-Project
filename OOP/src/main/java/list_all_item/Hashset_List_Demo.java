
package list_all_item;

import java.util.HashSet;


public class Hashset_List_Demo {
    
    public static void main(String[] args) {
        
        
    // Create a Hashset List in the java programming

   HashSet <String> FruitsName = new HashSet<>();
   
   
   // HashSet adding a all fruits Names in java programming
   
      FruitsName.add("Apple");
      FruitsName.add("Banana");
      FruitsName.add("Orange");
      FruitsName.add("Strwberry");
      FruitsName.add("Pomegranate");
     
      
     
      
      
        
        
        for(String f : FruitsName){
            
           System.out.println("Fruits Name : "+f);
            
        }
        
        System.out.println("Fruits Name Size : "+FruitsName.size());
        
         FruitsName.remove("Apple");
         
         System.out.println(FruitsName);
         
         FruitsName.clear();
         
         System.out.println("All Cleare : "+FruitsName);
         
        
         
          boolean b =  FruitsName.isEmpty();
         
         System.out.println("is Empty Result : "+b);
        
         
         
        
        
    }
    
}
