
package server_networking_programming;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.Scanner;


public class Clint_Demo {
    
    
    public static void main(String[] args) throws IOException{
        System.out.println("Clint Started...");
        Socket socket = new Socket("127.0.0.1",64560);
        System.out.println("Clint Conected...");
        
        ObjectOutputStream oos = new ObjectOutputStream(socket.getOutputStream());
        ObjectInputStream ois = new ObjectInputStream(socket.getInputStream());
        
        
        Scanner scanner = new Scanner(System.in);
        
        String serverMess = scanner.nextLine();
        
        oos.writeObject(serverMess); // send to server
        
        try {
            
              System.out.println("From Server : "+ois.readObject()); // Receive from server
            
        } catch (ClassNotFoundException e) {
            
            e.printStackTrace();
        }
        
      
    }
    
}
