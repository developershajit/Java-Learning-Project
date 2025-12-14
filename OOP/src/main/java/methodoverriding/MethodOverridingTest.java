
package methodoverriding;


public class MethodOverridingTest {
    
    public static void main(String[] args) {
        
        
        Teacher t = new Teacher();
        t.name = "Shajit Khan";
        t.age = 24;
        t.qualification = "Android Developer";
        
        t.DisplayInfomation();
        
        Person p = new Person();
        
        p.name = "Jubayer Hossain";
        p.age = 31;
        
        
        p.DisplayInfomation();
        
    }
    
    
    
}
