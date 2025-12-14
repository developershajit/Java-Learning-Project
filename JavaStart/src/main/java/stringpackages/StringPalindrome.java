
package stringpackages;




public class StringPalindrome {
    
    public static void main(String[] args) {
        
      String s1 = "123";
      
      StringBuffer sb = new StringBuffer(s1);
      
          String s2 = sb.reverse().toString();
          
           
      
        if (s1.equals(s2)) {
            
            System.out.println("Palindrom String : ");
        } else{
            
            System.out.println("Not a Palindrom String : ");
        }
        
    }
    
}
