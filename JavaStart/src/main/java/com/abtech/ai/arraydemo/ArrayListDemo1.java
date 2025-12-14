
package com.abtech.ai.arraydemo;

import java.util.ArrayList;

public class ArrayListDemo1 {
    
    public static void main(String[] args) {
        
        ArrayList<Integer> number = new ArrayList<>();
        
       System.out.println("ArrayList Size : "+number.size());
       
       
       // Adding ArrayList  in java programme
       number.add(10);
       number.add(20);
       number.add(30);
       number.add(40);
       number.add(4, 50);
       
       // ArrayList Printing in java Programme
         
        for(int x: number){
            
            System.out.print(" "+x);
        }
        System.out.println();
        System.out.println("ArrayList Size for Elements : "+number.size());
       
   
        boolean b =  number.isEmpty();
          System.out.println(b);
          
          // contains method check value Array list in java programme 
          boolean contain = number.contains(60);
          System.out.println("60 in the list : "+contain);
          
          // Indexof method check is value of index Array list in java programme
          int position = number.indexOf(50);
          System.out.println("50 value check index : "+position);
          
          // Set Method Replese in the value Array List in java programme 
           number.set(3, 60);
           System.out.println("3th index valve replese : "+number);
           
           
           // get Method in the value check Array List in java programme
          int see = number.get(3);
          System.out.println("Check get 3index value: "+see);
          
           
    }
    
}
