package multidimantional_array;



public class Multidimantion_Array {
    
    public static void main(String[] args) {
        
        
  String[][] name = {{"Shajit Khan","Arman","Rana","Abir"}, 
      
                    {"Shorif","Akash", "Monju","Mehedi"}
    
  };
  
        for (int row = 0; row < 2; row++) {
            
            for (int col = 0; col < 4; col++) {
                
                  
                      System.out.println("Name :"+name[row][col]);
           
            }
            
            
        }

    
    
       
        
        
        
        
    }
    
}
