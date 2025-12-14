
package list_all_item;

import java.util.LinkedList;


public class Linked_List_Demo {
    
    
    public static void main(String[] args) {
        
        
        
        LinkedList<String> countryNames = new LinkedList<>();
        
        countryNames.add("Afghanistan");
        countryNames.add("Bangladesh");
        countryNames.add("India");
        countryNames.add("America");
        countryNames.add(2, "Japan");
        countryNames.addFirst("Australia");
        countryNames.addLast("Canada");
       // countryNames.remove("India");
        //countryNames.remove(2);
       // countryNames.remove("America");
//       countryNames.removeFirst();
//       countryNames.removeLast();
         
        
        
        
        // using in for each loop in java programming
        
        for(String country : countryNames) {
            
           System.out.println("Country Names : "+country);
        }
        
        
        // Linkedlist size method java programming 
        
        System.out.println("Size of the LinkedList : "+countryNames.size());
        
        
        System.out.println("Select of the Country Name : "+countryNames.get(1));
        System.out.println("Select of the Country Name : "+countryNames.getFirst());
        System.out.println("Select of the Country Name : "+countryNames.getLast());
        
        
        // All LinkedList clear in java Programming 
        
        countryNames.clear();
        
        System.out.println("Country Name all cleare: "+countryNames);
        
        
        
        
        
    }
    
    
}
