
package com.abtech.ai.arraydemo;

import java.util.ArrayList;



public class ArrayListDemo2 {
    
    public static void main(String[] args) {
        
      ArrayList<Integer> number1 = new ArrayList<>();
      ArrayList<Integer> number2 = new ArrayList<>();
      ArrayList<Integer> number3 = new ArrayList<>();
      
      number1.add(10);
      number1.add(20);
      number1.add(30);
      number1.add(40);
        System.out.println("ArrayList Number 1 = "+number1);
      
      
      number2.add(1);
      number2.add(2);
      number2.add(3);
      number2.add(4);
        System.out.println("ArrayList Number2 = "+number2);
        
        // Addall method ArrayList number1 to ArrayList Number2 Adjust kora 
        number3.addAll(number1);
        System.out.println("ArrayList Number3 to Adding Number1 value = "+number3);
        
        // equals Method to ArrayList Number1 = ArrayList Number2 equals kora boolean data type er maddome ture/false answer
         boolean result =  number1.equals(number2);
         System.out.println("Number1 = Number 2 : "+result);
         
         // ArrayList number1 = ArrayList number2 euals kora
          
         result = number1.equals(number3);
         
         System.out.println("Number1 = Number3: "+result);
           
         
         
        
    }
    
}
