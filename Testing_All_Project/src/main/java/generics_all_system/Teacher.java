
package generics_all_system;


import java.util.List;


public class Teacher  {
    

  // Create a unbound return type method in java programme
   
  List<?> getList(List<?> list) {
      
      for(Object ob : list){
          
          System.out.println(ob);
          
      }

      return null;
    }
    

    
    
    
    
}
