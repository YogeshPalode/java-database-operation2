import java.sql.Connection;    // Interface used to represent a connection with the database
import java.sql.DriverManager;     // Class used to establish a connection with the database
import java.sql.*;   // Package that contains JDBC classes and interfaces


public class Connection1 {


    public static void main(String[] args) {

        // Fully qualified name of MySQL JDBC Driver class
        String mysqlDriver = "com.mysql.cj.jdbc.Driver";

        // JDBC URL: protocol + database type + host + port + database name
        String mysqlUrl = "jdbc:mysql://localhost:3306/first";

        // Database username
        String userName = "root";

        // Database password
        String password = "tiger";

        try {
            // Step 1: Register the MySQL JDBC Driver
            // Class.forName() loads the driver class into JVM memory
            // and creates a driver object internally
            Class.forName(mysqlDriver);

            // Step 2: Create a Connection object
            // DriverManager.getConnection() establishes a connection
            // between Java application and MySQL database
            Connection con = DriverManager.getConnection(mysqlUrl, userName, password);

            // Step 3: Close the connection
            // This releases database resources
            con.close();

            // If connection is established and closed successfully
            System.out.println(" Yogesh Appa Palode");
            System.out.println(" batch 2nd");
            System.out.println("CONNECTION SUCCESSFUL...");

        } catch (Exception ex) {
            // Handles any exception related to driver loading or connection
            ex.printStackTrace();
        }
    }
}
