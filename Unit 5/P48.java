import java.sql.*;
import java.util.Scanner;
public class JDBCPreparedInsert {
    public static void main(String[] args) {
        String url="jdbc:oracle:thin:@localhost:1521:XE";
        String user="system", password="your_password";
        try (Connection con=DriverManager.getConnection(url,user,password);
             Scanner sc=new Scanner(System.in)) {
            System.out.print("Roll no: "); int roll=sc.nextInt(); sc.nextLine();
            System.out.print("Name: "); String name=sc.nextLine();
            System.out.print("City: "); String city=sc.nextLine();
            String sql="INSERT INTO STUDENT(ROLLNO,NAME,CITY) VALUES(?,?,?)";
            try(PreparedStatement ps=con.prepareStatement(sql)) {
                ps.setInt(1,roll); ps.setString(2,name); ps.setString(3,city);
                System.out.println(ps.executeUpdate()+" row inserted");
            }
        } catch(SQLException e) { e.printStackTrace(); }
    }
}
