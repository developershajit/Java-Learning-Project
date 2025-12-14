
package stringpackages;

import javax.xml.transform.sax.SAXSource;


public class StringMethodDemo2 {
    
    public static void main(String[] args) {
        
        String firstName = "Shajit";
        String latName = " Khan";
        
        //=======================================================================
        System.out.println();
        // String (+) = Concatenation symbole String Method in java programme
        String fulName = firstName + latName;
        System.out.println("+ Concatenation = "+fulName);
        
        //=================================================================
        System.out.println();
        // String concat Method in java programme
        String fullName = firstName.concat(latName);
        System.out.println("String concat Method = "+fullName);
        
        //=================================================================
         System.out.println();
        // String toUpperCase Method in java programme
        String UpperName = fullName.toUpperCase();
              System.out.println("UpeerCase Name : "+UpperName);
              
         //==============================================================
               System.out.println();
         // String tolowerCase Method in java programme
         String LowerName = fullName.toLowerCase();
         System.out.println("LowerCase Name : "+LowerName);
         
         //============================================================
         
          System.out.println();
         // String startWith Method in java programme
         boolean first = firstName.startsWith("Sha");
          System.out.println("Fist = "+first);
          
          //====================================================
          
          System.out.println();
          // String endsWith Method in java programme
          boolean last = latName.endsWith("n");
          System.out.println("Last = "+last);
          
          //=============================================================
          
          System.out.println();
          
          // String Array in java programme
          String[] names = {"Shajit Khan","Anisul Islma","Jubayer Hossain"};
          
          // String printing eash for loop in java programme
          for(String x : names) {
              
              System.out.println("X : "+x);
          }
          
          //=========================================================
          
          System.out.println();
          
          String[] names1 = {"Arman Bhuiyan","Al Amin Bhuiyan","Shahinur Akther"};
          // String printin for loop in java programme
          for (int name = 0; name <names1.length; name++) {
            
              System.out.println("Name : "+names1[name]);
        }
        
         
        
        
        
        
    }
    
    
}
