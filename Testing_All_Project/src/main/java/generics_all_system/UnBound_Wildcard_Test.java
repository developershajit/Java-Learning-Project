
package generics_all_system;

import java.util.ArrayList;
import java.util.List;


public class UnBound_Wildcard_Test {
    
    public static void main(String[] args){
        
   // Create a Wrapper Class List in java programme     
    List <Integer> Intlist = new ArrayList<>();
    List <String> Sttlist = new ArrayList<>();
    
    
     Intlist.add(100);
     Intlist.add(101);
     Sttlist.add("Shajit Khan");
     Sttlist.add("Monju Hossen");
     
     new Teacher().getList(Intlist);
     new Teacher().getList(Sttlist);
     
 
     
        
        
        
    }
    
    
} 

