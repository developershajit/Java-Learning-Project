
package datepackages;

import java.util.Random;

public class CurrentRendomNumberDemo {
    
    public static void main(String[] args) {
        
      // First System Random Calss using in java programme
      Random random = new Random();
      // Printing in random number in java programme
      int RandomNumber = random.nextInt(123456);
     System.out.println("Random Number : "+RandomNumber);
     
     
     // Second System Random Number Math Class using in java programme
        int mathrandom = (int) (Math.random()*(123456));
        System.out.println("MathRandom : "+mathrandom);
     
        
      
    }
    
}
