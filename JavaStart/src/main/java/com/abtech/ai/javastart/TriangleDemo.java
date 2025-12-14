
package com.abtech.ai.javastart;

import java.util.Scanner;


public class TriangleDemo {
    
    public static void main(String[] args) {
       
        
        // Area of Triangle of Java Programmin
        double base, height, area;
        
        Scanner input = new Scanner(System.in);
        
        
        System.out.print("Enter Base : ");
        base = input.nextDouble();
        
        
        System.out.print("Enter Height : ");
        height = input.nextDouble();
        
        
        area = 0.5*base*height;
        
        System.out.println("Area of Triangle : "+area);
        
        // Area of Circal Calculate of Java Programming
        
        double redius, area2;
        
        System.out.print("Enter redius : ");
        redius = input.nextDouble();
        
        
        area = 3.1416 * redius * redius;
        
        System.out.println("Area of Circual : "+area);
        
        
    }
    
}
