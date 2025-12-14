
package server_networking_programming;

import java.util.logging.Level;
import java.util.logging.Logger;


public class MyRunnable {
    
    public static void main(String[] args)  {
        
        System.out.println("Main Thread Started....");
        
        MyThread myThread1 = new MyThread(1);
        MyThread myThread2 = new MyThread(2);
        
        System.out.println("My Thread 1 isAlive : "+myThread1.thread.isAlive());
        System.out.println("My Thread 2 isAlive : "+myThread2.thread.isAlive());
        
        try {
            
            myThread1.thread.join();
            myThread2.thread.join();
            
        } catch (Exception e) {
            
            e.printStackTrace();
        }
        
        System.out.println("Main Thread Exiting...");
        
        System.out.println("My Thread 1 isAlive : "+myThread1.thread.isAlive());
        System.out.println("My Thread 2 isAlive : "+myThread2.thread.isAlive());
        
        
        
        
        
      
      
        
    }
    
}


