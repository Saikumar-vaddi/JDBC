import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class inserting {
    static void main(String[] args) throws Exception {
        String url="jdbc:mysql://localhost:3306/sai";
        String username="root";
        String password="sai@628";
        String sql ="insert into stdd values(?,?,?)";
        Connection c = DriverManager.getConnection(url,username,password);
        PreparedStatement p =c.prepareStatement(sql);
        p.setInt(1,7);
        p.setString(2,"nivaas");
        p.setInt(3,90);

        int rows =p.executeUpdate();
        System.out.println(rows+"success");
    }
}
