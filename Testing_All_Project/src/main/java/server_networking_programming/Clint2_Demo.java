
package server_networking_programming;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.xml.transform.Source;


public class Clint2_Demo {
    
   public static void main(String[] shajit) throws IOException{
       
           System.out.println("Clint Started....");
           
           Socket socket = new Socket("127.0.0.1",22222);
           
           System.out.println("clint Connected.....");
           
           
            ObjectOutputStream OutputSend = new ObjectOutputStream(socket.getOutputStream());
           ObjectInputStream InputReccived = new ObjectInputStream(socket.getInputStream()); 
          
           while (true) {           
           
       
           Scanner input = new Scanner(System.in);
           
           System.out.print("Enter a input : ");
           String message = input.nextLine();
           
               if (message.equals("exit")) 
                   
                   break;
              
            
           OutputSend.writeObject(message);
           OutputSend.flush();
           
       try {
           
           System.out.println("From Server : "+InputReccived.readObject());
           
       } catch (ClassNotFoundException ex) {
          
           ex.printStackTrace();
          
           
       }
         
       }
          
       
       
       
       
       
       
   } // main method end
    

    
} // clint2_Demo end
