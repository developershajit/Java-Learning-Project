
package oopwraperpackages;


public class WrapperTypeDemo {
 
    public static void main(String[] args) {
        
        
        //primitive -> Object convert == Autoboxing
        int x = 10;
        Integer y = Integer.valueOf(x);
       System.out.println(y);
       
       
        Integer z = (x); // Integer.valueOf(x);
       System.out.println("z = "+z);
       
       
       //Object -> primitive == unboxing
       Integer a = 30;
       int b = a.intValue();
        System.out.println("a = "+b);
        
        //=================================
        
            //Object -> primitive == unboxing
       Integer c = 30;
       int d = c;
        System.out.println("c = "+d);
       
       
        
    }
}
