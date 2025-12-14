
package list_all_item;

import java.util.Hashtable;


public class HashTable_List_Demo {
    
    public static void main(String[] agrs){
        
        
   // Using Hashtable Class in the java programming
   
   Hashtable <String, Double> table = new Hashtable<>();
   
   table.put("Shajit Khan", 3.42);
   table.put("Sharif Khan", 3.20);
   table.put("Monju Hossen", 3.40);
   table.put("Akash Miha", 3.45);
   table.put("Mehedi Miha", 3.24);
   
   
        System.out.println("Shajit Khan Grade Point : "+table.get("Shajit Khan"));
        System.out.println("Sharif Khan Grade Point : "+table.get("Sharif Khan"));
        System.out.println("Monju Hossen Grade Point : "+table.get("Monju Hossen"));
        
        
        System.out.println("table size : "+table.size());
        
        table.replace("Shajit Khan",3.52);
        
        System.out.println("Shajit Khan replace Grade Point : "+table.get("Shajit Khan"));
        
        table.replace("Monju Hossen", 3.40, 3.45);
        
        System.out.println("Monju Hossen replace Grade Point : "+table.get("Monju Hossen"));
        
        
        table.clear();
        System.out.println("table all cleare : "+table);
        
      boolean valve =  table.isEmpty();
      
        System.out.println("Table is Empty : "+valve);
        
        
    }
    
}
