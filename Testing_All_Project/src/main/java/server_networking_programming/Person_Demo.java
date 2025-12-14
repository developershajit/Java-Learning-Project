
package server_networking_programming;


public class Person_Demo implements Runnable{
    
    Printer_Demo print; // Instant Printer_Demo class object crate in java programme
    String name; // Instant Variable in java programme
    int pages; // Instant Variable in java Programme
    Thread thread; // Instant Variable in java Programme
    
    

    public Person_Demo(String name, Printer_Demo print, int pages) { // Create a Person_Demo class Consturctor in java programme
       
        thread = new Thread(this);
        this.print = print;
        this.name = name;
        this.pages = pages;
        thread.start();
        
    }

    
    
    
    @Override
    public void run() {
        
        synchronized (print) {
            
            print.printAssingment(this);
        }
        
        
       
    }
    
    
    
    
    
}
