
package statickeyword;


public class StaticMethod {
    
    
    // non static variable 
    String name = "Shajit Khan";
    
    // static variable 
    static  String work = "Android Developer";
    
    
    
    
    //non static method in java programme
    void Display () {
       
        System.out.println("I am non static method in java programme");
        
        System.out.println("Name: "+name);
    }
    
    
    // Static Method in java programmme
    
    static  void Display2 (){
        
       
      System.out.println("I am static method in java programme");
       System.out.println("Work : "+work);
        
      
    }
    
    
}
