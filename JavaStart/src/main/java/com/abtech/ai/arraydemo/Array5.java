
package com.abtech.ai.arraydemo;

import java.util.Arrays;


public class Array5 {
    
    public static void main(String[] args) {
        
        int[] number = {10, -3,-1, -5, 40,50};
        Arrays.sort(number);
        
        String[] name = {"Shajit","Anis","Monju","Nazmul"};
        Arrays.sort(name);
        
        
        //Asending arrays.sort for loop in java programme
        for (int array = 0; array <6; array++) {
            
            System.out.print(" "+number[array]);
        }
        System.out.println();
        
        //Desinding arrys.sort for looop in java programme
        for (int i =5; i>=0; i--) {
            
            System.out.print(" "+number[i]);
        }
        
        //======================================================
        System.out.println();
        System.out.println("Sorting by String");
        //String Asiending for loop in java programme
        for (int i = 0; i <4; i++) {
            
            System.out.print(" "+name[i]);
        }
        
        System.out.println();
        // Desiendign String for loop in java  programme
        for (int i=3; i>=0; i--) {
            
            System.out.print(" "+name[i]);
        }
        
        
        
    }
    
}
