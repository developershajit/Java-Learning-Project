
package com.abtech.ai.arraydemo;


import java.util.ArrayList;

import java.util.Collections;

public class ArrayListDemo3 {
    
    public static void main(String[] args) {
        
        ArrayList<Integer> number = new ArrayList<>();
        
        number.add(10);
        number.add(-3);
        number.add(30);
        number.add(50);
        
        // ArrayList printing in java programme
        System.out.println("ArrrayList Defolt value = "+number);
        
        //==========================================================================
        
        // ArrayList Sorting Ascending value printing in java programme
         Collections.sort(number);
         
        System.out.println("ArrayList Ascending valve = "+number);
        
        //==============================================================
        
        // ArrayList Sorting Dscending valve printing in java programme
        Collections.sort(number,Collections.reverseOrder());
        
        System.out.println("ArrayList Dscendig valve = "+number);
        
    }
    
}
