import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class updat {
    static void main(String[] args) throws Exception {
        String url="jdbc:mysql://localhost:3306/sai";
        String username="root";
        String password ="sai@628";
        String sql ="update stdd set id =2 where id=?";
        Connection c = DriverManager.getConnection(url,username,password);
        PreparedStatement p =c.prepareStatement(sql);
        p.setInt(1,20);
        int rows = p.executeUpdate();
        System.out.println(rows);

    }
}
