
package stringpackages;


public class StringBufferDemo1 {
    
    public static void main(String[] args) {
        
        StringBuffer sb = new StringBuffer("Shajit Khan ");
      System.out.println(sb);
      
      
      // StringBuffer append Method in java programme
       sb.append("App Developer ");
       sb.append(2023);
        System.out.println(sb);
        
        // StringBuffer delete Start and end Method in java programme
        sb.delete(0, 6);
        System.out.println(sb);
        
        // New StringBuffer in java Programme
        StringBuffer sb1 = new StringBuffer("This is a Android developer");
        System.out.println(sb1);
        
        //StringBuffer delete Method in java programme
        sb1.deleteCharAt(5);
        System.out.println(sb1);
        
        //StringBuffer reverse Method in java programme
        sb1.reverse();
        System.out.println(sb1);
        
        
        //StringBuffer setlentght Method in java programme
        sb.setLength(5);
        System.out.println(sb);
        
       
      
      
        
    }
    
}
