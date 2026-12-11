import javax.xml.transform.Result;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class selec {
    public static void main(String[] args) throws Exception{

        String url="jdbc:mysql://localhost:3306/sai";
        String username="root";
        String password="sai@628";
        String sql ="select * from stdd";
        Connection c = DriverManager.getConnection(url,username,password);
        PreparedStatement p = c.prepareStatement(sql);
        ResultSet rs = p.executeQuery();

        while( rs.next()){
            System.out.println(""+rs.getInt("id"));
            System.out.println(""+rs.getString("sname"));


        }


    }
}
