
package oopwraperpackages;


public class PrimitiveVsStringDemo {
    
    
    public static void main(String[] args) {
        
        // Primitive type convert to String in java Programme
        
        // int valve convert to String 
        int i = 30;
        String s = Integer.toString(i); // Integer Wrapper Class type to String
        System.out.println("S = "+s);
        
        //double value convert to String
        double d = 10.0;
        String d1 = Double.toString(d); // Double Wrapper Class type to String
        System.out.println("D1 = "+d1);
        
        
        //char value convert to String
        char c = 'A';
        String c1 = Character.toString(c);// Character Wrapper Class type to String
        System.out.println("C1 = "+c1);
        
        
        //float valve convert to String
        float f = 50.00f;
        String f1 = Float.toString(f);// Float Wrapper Class type to String
        System.out.println("F1 = "+f1);
        
        
        // boolean valve convert to String
        boolean b = true;
        String b1  = Boolean.toString(b);// Boolean Wrapper Class type to String
        System.out.println("B1 = "+b1);
        
    }
}
