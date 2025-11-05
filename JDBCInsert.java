

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;


class JDBCInsert {
    public static void main(String args[]) {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/college", "root", "your_password"
            );

            PreparedStatement ps = con.prepareStatement("INSERT INTO students VALUES(?, ?)");

            ps.setString(1, "Rudraksh");
            ps.setInt(2, 101);

            ps.executeUpdate();

            System.out.println("Connection Successful");
            System.out.println("Record Inserted");

            con.close();
        } 
        catch (Exception e) {
            System.out.println(e);
        }
    }
}
