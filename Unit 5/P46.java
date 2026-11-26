import java.sql.*;
import java.util.Scanner;
public class JDBCUpdate {
    public static void main(String[] args) {
        String url="jdbc:oracle:thin:@localhost:1521:XE";
        String user="system", password="your_password";
        try (Connection con=DriverManager.getConnection(url,user,password);
             Scanner sc=new Scanner(System.in)) {
            System.out.print("Roll no to update: "); int roll=sc.nextInt(); sc.nextLine();
            System.out.print("New city: "); String city=sc.nextLine();
            String sql="UPDATE STUDENT SET CITY=? WHERE ROLLNO=?";
            try(PreparedStatement ps=con.prepareStatement(sql)) {
                ps.setString(1,city); ps.setInt(2,roll);
                System.out.println(ps.executeUpdate()+" row updated");
            }
        } catch(SQLException e) { e.printStackTrace(); }
    }
}
