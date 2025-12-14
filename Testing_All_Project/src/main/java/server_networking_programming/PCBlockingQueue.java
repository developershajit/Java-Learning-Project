
package server_networking_programming;

import java.util.Collection;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;



public class PCBlockingQueue { // main class in java programme
    
    public static void main(String[] agrs){
        
        BlockingQueue<String> queue = new ArrayBlockingQueue<>(7);
        
        Producer producer1 = new Producer(queue, "Raju_Shape");
       Consumer_Demo consumer1 = new Consumer_Demo(queue, "Monju");
       Consumer_Demo consumer2 = new Consumer_Demo(queue, "Shajit");
        
       
        
        
        
        
        
        
        
    }
    
}
