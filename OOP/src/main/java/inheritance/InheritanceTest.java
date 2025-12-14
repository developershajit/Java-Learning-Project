
package inheritance;


public class InheritanceTest {
    
    public static void main(String[] args) {
        
        
        Teacher t1 = new  Teacher();
        
        t1.name ="Shajit Khan";
        t1.age = 23;
        t1.qualification = "Diploma Enginerr";
        
        t1.DisplayInformation2();
        
        t1.name = "Arman Bhuiyan";
        t1.age = 25;
        t1.qualification = "Software Enginer";
        t1.DisplayInformation2();
        
        Teacher t2 = new Teacher();
        
        t2.name = "Jubayer Hossain";
        t2.age = 31;
        t2.qualification = "Enterprenur";
        t2.DisplayInformation2();
    }
    
}
