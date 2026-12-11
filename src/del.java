import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class del {
    static void main(String[] args) throws Exception {
        String url = "jdbc:mysql://localhost:3306/sai";
        String username = "root";
        String password = "sai@628";
        String sql = "DELETE from stdd where id=?" ;
        Connection c = DriverManager.getConnection(url, username, password);
        PreparedStatement p = c.prepareStatement(sql);
       p.setInt(1,5);

        int rows = p.executeUpdate();
        System.out.println(rows + "success");
    }
}