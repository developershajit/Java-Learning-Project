
package com.abtech.ai.javastart;


public class BitwiseOperator {
    
    public static void main(String[] args) {
        
        int a= 40, b=20, check;
        
        check = a&b;
        System.out.println("a&b: "+check);
        
        check = a|b;
        
        System.out.println("a|b: "+check);
        
        check = a^b;
        
        System.out.println("a^b: "+check);
        
        check = a>>3;
        
        System.out.println("a>>3: "+check);
        
        check = a<<3;
        
        System.out.println("a<<3: "+check);
    }
    
}
