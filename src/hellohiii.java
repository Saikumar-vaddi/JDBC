import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class hellohiii {
    static void main(String[] args) throws Exception{
        String url="jdbc:mysql://localhost:3306/dept";
        String username = "root";
        String password ="sai@628";
      //  String sql ="select * from dept";

        Connection c = DriverManager.getConnection(url,username,password);
        System.out.println("success");
       // PreparedStatement p = c.prepareStatement(sql);
      //  ResultSet r = p.executeQuery();
     //   while(r.next()){
        //  System.out.println(r.getInt("deptno"));
      // };


    }
}
