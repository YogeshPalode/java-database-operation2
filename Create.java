import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.*;

public class Create {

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
            System.out.println(" batch 2 nd");
            System.out.println("CONNECTION SUCCESSFUL...");



            PreparedStatement stml1=con.prepareStatement(" create table If Not Exists employee(id int primary key ,name varchar(20),email varchar(40),city varchar(30),contact int )");
          int  count=stml1.executeUpdate();
          /*
          PreparedStatement stml2=con.prepareStatement(" insert into employee values (1,'yogesh','palodeyogesh107','jalna',969669696)");
          int count2=stml2.executeUpdate();
          if(count2 > 0)
          {
              System.out.println(" insert successfully");
          }
          */
            /*
            PreparedStatement stml3=con.prepareStatement("update employee set city='rajur' where id=1");
            int count3=stml3.executeUpdate();
            if(count3 > 0)
            {
                System.out.println("update sucessfully");
            }
             */
            PreparedStatement stml4=con.prepareStatement("delete from employee where id=1");
            int count4=stml4.executeUpdate();
            if(count4 > 0)
            {
                System.out.println(" delete successfully");
            }

          con.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}