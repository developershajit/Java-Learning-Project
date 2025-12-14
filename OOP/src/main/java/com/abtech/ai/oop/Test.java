
package com.abtech.ai.oop;


public class Test {
    
    public static void main(String[] args) {
        
        
         TeacherDemo teacher1 = new TeacherDemo();
         
         // teacher1 All Information in java programme
         teacher1.setInformation("Shajit Khan", "National Polytechnic", 23);
         teacher1.DisplayInformation();
         
         // teacher1 to teacher2 space create in java programme
         System.out.println();
         
         // teacher2 All Information in java programme
         TeacherDemo teacher2 = new TeacherDemo();
         teacher2.setInformation("Anisul Islam", "Leding Univercity", 33);
         teacher2.DisplayInformation();
         
         // teacher2 to teacher3 space create in java programme
         System.out.println();
         
        // teacher3 All Information in java programme
         TeacherDemo teacher3 = new TeacherDemo();
         teacher3.setInformation("Jubayer Hossain", "Militally Univercity", 30);
         teacher3.DisplayInformation();
        
        
    }
    
}
