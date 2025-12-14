
package stringpackages;


public class StringMethodDemo4 {
    
    public static void main(String[] args) {
        
        String s1 = "  This is my country  ";
        System.out.println(s1);
        
        // String replace method in java programme
        String replace = s1.replace(s1, "This is Shajit Khan");
        System.out.println(replace);
        
        
        // String split Method in java programme
        String[] split = s1.split("T");
       
        
        for(String x : split) {
            
             System.out.print(x);
        }
        
        
        
    }
    
}
