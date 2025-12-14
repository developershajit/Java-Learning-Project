
package oopwraperpackages;


public class StringToPrimitiveTypeConvertDemo {
    
    public static void main(String[] args) {
        
        // String to Primitive type convert in java programme
        //++++++++++++++++++++++++++++++++++++++++++++++++++++++++
        
        // First System Primitive Type Parsce Primitive Type
       //=======================================================
       // String to convert int Primitive Type
        String s1 = "123";
        int i = Integer.parseInt(s1);
        System.out.println("I = "+i);
        
        // String to convert double Primitive Type
        String s2 = "10.1";
        double d = Double.parseDouble(s2);
        System.out.println("d = "+d);
        
        //String to convert boolean Primitive Type
        String s3 = "true";
        boolean b = Boolean.parseBoolean(s3);
        System.out.println("b = "+b);
       //===========================================================
       
       // Second System Primitive Type valveof Primitive Type
       
       // String to convert int Primitive type
       String s4 = "2233";
       int i1 = Integer.valueOf(s4);
        System.out.println("I1 = "+i1);
        
        
        //String to convert double primitive type
        String s5 = "500.3";
        double d1 = Double.valueOf(s5);
        System.out.println("d1 = "+d1);
        
        // String to convert boolean primitive type
        String s6 = "false";
        boolean b1 = Boolean.valueOf(s6);
        System.out.println("b1 = "+b1);
       
        
    }
    
}
