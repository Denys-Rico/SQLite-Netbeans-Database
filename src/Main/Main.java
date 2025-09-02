
package Main;

import Config.config;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
       config cf = new config();
       cf.connectDB();
       Scanner sc = new Scanner(System.in);
       
     
        System.out.println("Enter Name: ");
        String name = sc.next();
        System.out.println("Enter Gender: ");
        String gender = sc.next();
        
        String sql = "INSERT INTO tbl_students( s_name, s_gender) VALUES ( ?, ?)";
        
        cf.addRecord(sql, name, gender);
    }

}
