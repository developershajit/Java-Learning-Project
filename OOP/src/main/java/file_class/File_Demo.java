
package file_class;

import java.io.File;





public class File_Demo {
    
    public static void main(String[] args) {
        
        
         // Using a File class in the java programme
    
    File dir = new File("C:/Users/shajit khan/OneDrive/Desktop/Person");
    
    // File Class using Create a Directory in the java programme
    
       dir.mkdir();
       
      // File Location Know in the java programme
      
      String pathlocation =  dir.getAbsolutePath();
      
        System.out.println("File Location : "+pathlocation);
        
       String path =  dir.getPath();
       
        System.out.println("File Just Path : "+path);
        
        String Name = dir.getName();
        System.out.println("Directory Name : "+Name);
        
      // Directory Length in the java programme
      
        System.out.println("File Length : "+  dir.length());
        
        
        dir.delete();
        
        System.out.println("name : "+dir.getName());
        
        dir.mkdir();
        
        System.out.println("Name : "+dir.getName());
        
     // Know Create a file using a File Class in the java programme
     
       
     
     File file1 = new File(path+"/student.txt");
     File file2 = new File(path+"/teacher.txt");
     
    // Using a Execption Handaling in the java programme
    
        try {
            
         // code here now in the java programme
        file1.createNewFile();
        file2.createNewFile();
         
            System.out.println("file are created");
            
            
        } catch (Exception e) {
            
       
            System.out.println("Execption Result : "+e);
        }
        
        
        if (file1.exists() && file2.exists()) {
            
            System.out.println("file exists ");
            
        } else{
           
            System.out.println("file not exists");
        }
       
        
    
        
        
    }
    
  
    
}
