
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;
import java.sql.*;

public class Parameterized {

    public static void main(String[] args) {

        String mysqlDriver = "com.mysql.cj.jdbc.Driver";
        String mysqlUrl = "jdbc:mysql://localhost:3306/first";
        String userName = "root";
        String password = "tiger";
        try {
//Register Driver
            Class.forName(mysqlDriver);
//Create Connection
            Connection con = DriverManager.getConnection(mysqlUrl, userName, password);
            System.out.println(" Yogesh Appa palode");
            System.out.println(" batch 2nd");
            System.out.println("CONNECTION SUCCESSFUL...");

            Scanner sc=new Scanner(System.in);
            /*
            System.out.println(" enter your id");
            int id=sc.nextInt();
            System.out.println(" enter your name");
            String name=sc.next();
            System.out.println(" enter your email");
            String email=sc.next();
            System.out.println(" enter your city");
            String city=sc.next();
            System.out.println(" enter your contact");
            int contact=sc.nextInt();

            PreparedStatement stml1=con.prepareStatement(" insert into employee values (?,?,?,?,?)");
            stml1.setInt(1,id);
            stml1.setString(2,name);
            stml1.setString(3,email);
            stml1.setString(4,city);
            stml1.setInt(5,contact);
            int count=stml1.executeUpdate();
            if(count > 0)
            {
                System.out.println(" successfully inseted");
            }
*/
    /*
            System.out.println(" enter your id");
            int id=sc.nextInt();
            System.out.println(" enter your contact");
            int contact=sc.nextInt();

            PreparedStatement stml2=con.prepareStatement("update employee set contact=? where id=?");
             stml2.setInt(1,contact);
             stml2.setInt(2,id);
             int count2=stml2.executeUpdate();
             if(count2 > 0)
             {
                 System.out.println(" update successfully");
             }

     */
            System.out.println(" enter your city");
            String city=sc.next();
            PreparedStatement stml4=con.prepareStatement(" select * from employee where city=?");
            stml4.setString(1,city);
            ResultSet rs=stml4.executeQuery();
            while(rs.next())
            {
                System.out.print(rs.getInt("id")+"\t");
                System.out.print(rs.getString("name")+"\t");
                System.out.print(rs.getString("email")+"\t");
                System.out.print(rs.getString("city")+"\t");
                System.out.print(rs.getInt("contact")+"\t");
            }




            con.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}