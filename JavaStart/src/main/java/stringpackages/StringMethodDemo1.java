
package stringpackages;


public class StringMethodDemo1 {
    
    public static void main(String[] args) {
        
        
        String name = "Shajit Khan";
        String name1 = new String("Jubayer Hossain");
        
        
        System.out.println("Name: "+name);
        System.out.println("Name1: "+name1);
        
         int len = name.length();
         System.out.println("Name Lenght is : "+len);
         
          if (name.equalsIgnoreCase(name1)) {
            
              System.out.println("Equals");
        }
          else{
              
              System.out.println("Not Equals");
              
          }
          
          // String Contains Method use for java programme
          
          boolean con = name.contains(name1);
          System.out.println("Name = Name1 : "+con);
          
          // String isEmpty Method in java programme
          boolean b = name.isBlank();
          System.out.println(b);
         
          // String replace Method in java programme
          
           String n = name.replace(name, "Anis Islam");
            
            System.out.println(n);
            
            // String replace Method 2 in java programme
            String nam = name1.replace(name1, "Jubayer Hossain");
            System.out.println(nam);
            
           
              
            
        
    }
    
    
}
