
package datepackages;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;


public class CurrentTimeDemo {
    
    public static void main(String[] args) {
        // Time Class in java
        LocalTime time = LocalTime.now();
        System.out.println("Time :"+time);
        
        // Customize DateTimeformatter Using in java programme
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("hh:mm:ss a");
       String Timeformat = time.format(formatter);
        System.out.println("Timeformat : "+Timeformat);
        
        
    }
    
}
