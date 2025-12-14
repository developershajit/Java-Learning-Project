
package com.abtech.ai.javastart;

import java.util.Scanner;


public class TemperatureDemo {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        // ==================== Temperature here code Celsius of Fahernheit ================================= 
        double cls, far;
        
        System.out.print("Enter Celsius : ");
        cls = input.nextDouble();
        
        far = 1.8 * cls + 32;
        
        System.out.println("Temperature of Fahrenheit: "+far);
        
        
        //+++++++++++++++++++++++++++ Temperatuer here code Fahrenheit of Celsius ++++++++++++++++++++++++++
        
        double fahrenheit, celsius;
        
        System.out.print("Enter Fahrenheit : ");
        fahrenheit = input.nextDouble();
        
        
        celsius = 0.5556 *(fahrenheit - 32);
        
        System.out.println("Temperature of Celsius : "+celsius);
        
    }
    
}
