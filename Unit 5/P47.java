import java.sql.*;
import java.util.Scanner;
public class JDBCDelete {
    public static void main(String[] args) {
        String url="jdbc:oracle:thin:@localhost:1521:XE";
        String user="system", password="your_password";
        try (Connection con=DriverManager.getConnection(url,user,password);
             Scanner sc=new Scanner(System.in)) {
            System.out.print("Roll no to delete: "); int roll=sc.nextInt();
            String sql="DELETE FROM STUDENT WHERE ROLLNO=?";
            try(PreparedStatement ps=con.prepareStatement(sql)) {
                ps.setInt(1,roll); System.out.println(ps.executeUpdate()+" row deleted");
            }
        } catch(SQLException e) { e.printStackTrace(); }
    }
}
