import java.sql.*;
import java.util.Scanner;
public class JDBCPreparedDisplay {
    public static void main(String[] args) {
        String url="jdbc:oracle:thin:@localhost:1521:XE";
        String user="system", password="your_password";
        try (Connection con=DriverManager.getConnection(url,user,password);
             Scanner sc=new Scanner(System.in)) {
            String sql="SELECT ROLLNO,NAME,CITY FROM STUDENT";
            try(Statement st=con.createStatement(); ResultSet rs=st.executeQuery(sql)) {
                while(rs.next()) System.out.println(rs.getInt("ROLLNO")+" "+rs.getString("NAME")+" "+rs.getString("CITY"));
            }
        } catch(SQLException e) { e.printStackTrace(); }
    }
}
