
package stringpackages;

public class StringMethodDemo3 {
    
    public static void main(String[] args) {
        
        String conutry = "  Bangladesh is my country  ";
        System.out.println(conutry);
        
        
        // String Method charAt in java programme
         char ch = conutry.charAt(2);
         System.out.println("Ch = "+ch);
         
         // String Method codepointAt in java programme 
          int value = conutry.codePointAt(1); // codepointAt print a ascii valve in java programme
          System.out.println("Valve = "+value);
          
          // String Method indexof in java programme 
         int a = conutry.indexOf("is");
         System.out.println("first index Position = "+a);
         
         // String Method lastindexof in java programme
         int b = conutry.lastIndexOf("co");
         System.out.println("Last Index Position = "+b);
         
         // String Method Trim in java programme
         String trim = conutry.trim();
         System.out.println("Trim = "+trim);
         
         
         
        
    }
    
}
