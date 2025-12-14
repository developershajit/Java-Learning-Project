
package queue_java_programme;

import java.util.Queue;


public class Queue_Demo {
    
 private int front = 0;
 private int rear = -1;
 private int totalItem = 0;
 private int num;
 
 String[] queueArray;
 
 //================================================================================
 
    public Queue_Demo(int num) {   // Create a Constructor in the Java Programme
         
        this.num = num;
        queueArray = new String[num];
        
        
    }

        
    boolean QueueFull(){
        
        if (rear == num) {
            
            System.out.println("Queue is alrady full");
           
            return true ;
            
        }
        
        return false;
        
    }
    
    
    boolean isEmty(){
        
        if (front == rear) {
            
            System.out.println("");
            
        }
        
        return false;
    }
   
    
    
 
    
    void enqueue(String name){ // enqueue method adding array String in java programme
        
        rear++;
        queueArray [rear] = name ;
        
        totalItem ++;
        
    }
    
    
    String dequeue(){ 
// dequeue method remove array string data in java programme
      
        String temp = queueArray[front];
        
        front++;
       totalItem --;
       
       return temp;
        
        
    }
    
    
 
 
 
    
    
    
    
    
    
    
}
