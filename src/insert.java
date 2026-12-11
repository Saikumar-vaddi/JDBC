import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class insert {
    public static void main(String[] args) throws Exception {

        String url = "jdbc:mysql://localhost:3306/dept";
        String username = "root";
        String password = "sai@628";

        Connection c = DriverManager.getConnection(url, username, password);

        System.out.println("Successful connection");

        String sql = "INSERT INTO dept VALUES (?, ?, ?)";

        PreparedStatement p = c.prepareStatement(sql);

        p.setInt(1, 1);
        p.setString(2, "Sai");
        p.setString(3, "Developer");

        int rows = p.executeUpdate();

        System.out.println(rows + " record inserted successfully");

        p.close();
        c.close();
    }
}