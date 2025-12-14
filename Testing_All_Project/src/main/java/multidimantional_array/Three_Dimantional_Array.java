
package multidimantional_array;

public class Three_Dimantional_Array {
    
    public static void main(String[] shajit){
        
        
    int[][][] number = new int[3][4][3];
    
    // down page 0
      number[0][0][0] = 10;
      number[0][1][0] = 20;
      number[0][2][0] = 30;
      number[0][3][0] = 40;
      //down page 1
      number[0][0][1] = 50;
      number[0][1][1] = 60;
      number[0][2][1] = 70;
      number[0][3][1] = 80;
      //down page 2
      number[0][0][2] = 90;
      number[0][1][2] = 100;
      number[0][2][2] = 110;
      number[0][3][2] = 120;
      
      // Below the Row Change in java Programme 
      
          // down page 0
      number[1][0][0] = 300;
      number[1][1][0] = 310;
      number[1][2][0] = 320;
      number[1][3][0] = 330;
      //down page 1
      number[1][0][1] = 340;
      number[2][1][1] = 350;
      number[1][2][1] = 360;
      number[1][3][1] = 370;
      //down page 2
      number[1][0][2] = 380;
      number[2][1][2] = 390;
      number[1][2][2] = 400;
      number[1][3][2] = 410;
      
      
      
      
        for (int page = 0; page <number.length; page++) { // page for loop start in the java programming
            
            System.out.println("========== page = "+page+" Start =================");
            
            for (int row = 0; row <number.length; row++) { // row for loop Start in the java programming
                
                System.out.println("=========== row = "+row+" ===================");
                
                for (int colum = 0; colum <number[row].length; colum++) { // colum for loop Start in the java Programming
                    
                    System.out.printf("[row:%d], [col:%d], [page:%d] => Value :%d\n",row,colum,page, number[row][colum][page]);
                 
                   
                } // colum for loop end in the java programming 
                
                
                System.out.println();
                
            } // row for loop end in the java programming 
            
           System.out.println("=========  Page = "+page+" End =======================\n");
           
            
        } // Page for loop end in the java programming
        
        
      
      //================================++++++++++++++++++++++++++++=======================================
     
        
    } // main method end in java programme
    
} // Three_Dimantional_Array class end in java programme
