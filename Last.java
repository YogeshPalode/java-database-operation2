import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class Last {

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
            System.out.println(" Yogesh Appa Palode");
            System.out.println(" batch 2nd");
            System.out.println("CONNECTION SUCCESSFUL...");
            PreparedStatement stml=con.prepareStatement("create table If Not Exists product(id int,name varchar(20),price double,quantity int)");
            int count=stml.executeUpdate();



            Scanner sc=new Scanner(System.in);
            /*
            System.out.println(" inter id");
            int id=sc.nextInt();
            System.out.println(" enter name");
            String name=sc.next();
            System.out.println(" enter price");
            double price=sc.nextDouble();
            System.out.println(" enter quantity");
            int quantity=sc.nextInt();
            PreparedStatement stml2=con.prepareStatement(" insert into product values (?,?,?,?)");
            stml2.setInt(1,id);
            stml2.setString(2,name);
            stml2.setDouble(3,price);
            stml2.setInt(4,quantity);
            int count2=stml2.executeUpdate();
            if(count2 > 0)
            {
                System.out.println(" insert successfully");
            }
*/
/*
            System.out.println("Enter product id:");
            int id = sc.nextInt();

            System.out.println("Enter new quantity:");
            int quantity = sc.nextInt();

            PreparedStatement pstmt =
                    con.prepareStatement("UPDATE product SET quantity=? WHERE id=?");

            pstmt.setInt(1, quantity);
            pstmt.setInt(2, id);

            int count4 = pstmt.executeUpdate();

            if (count4 > 0) {
                System.out.println("Quantity updated successfully");
            }
*/

            System.out.println("Enter product id:");
            int id = sc.nextInt();
            PreparedStatement stml5=con.prepareStatement(" delete  from employee where id=?");
            stml5.setInt(1,id);
            int count5=stml5.executeUpdate();
            if(count5 > 0)
            {
                System.out.println(" deleted successfully");
            }

            con.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}