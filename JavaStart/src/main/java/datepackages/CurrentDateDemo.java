
package datepackages;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.Year;
import java.util.Date;



public class CurrentDateDemo {
    
    public static void main(String[] args) {
        
       // java Date Class using in java programme
        Date date = new Date();
        System.out.println("Date : "+date);
        
        // Customize Date in java programme
        //Using DateFormat dateformat name new keyword dara object creat in java programme
         DateFormat dateFormat = new SimpleDateFormat("\nhh:m a\ndd/MM/YYYY");
        String currentDate =  dateFormat.format(date);
        System.out.println(currentDate);
                
        
    }
  
   
}
