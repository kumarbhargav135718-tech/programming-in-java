import java.sql.*;
import java.util.Scanner;
public class JDBCPreparedUpdateDelete {
    public static void main(String[] args) {
        String url="jdbc:oracle:thin:@localhost:1521:XE";
        String user="system", password="your_password";
        try (Connection con=DriverManager.getConnection(url,user,password);
             Scanner sc=new Scanner(System.in)) {
            System.out.print("Enter roll no: "); int roll=sc.nextInt(); sc.nextLine();
            System.out.print("Action (U=update city, D=delete): "); String action=sc.nextLine();
            if(action.equalsIgnoreCase("U")) {
                System.out.print("New city: "); String city=sc.nextLine();
                try(PreparedStatement ps=con.prepareStatement("UPDATE STUDENT SET CITY=? WHERE ROLLNO=?")) {
                    ps.setString(1,city); ps.setInt(2,roll); System.out.println(ps.executeUpdate()+" row updated");
                }
            } else if(action.equalsIgnoreCase("D")) {
                try(PreparedStatement ps=con.prepareStatement("DELETE FROM STUDENT WHERE ROLLNO=?")) {
                    ps.setInt(1,roll); System.out.println(ps.executeUpdate()+" row deleted");
                }
            } else System.out.println("Invalid action");
        } catch(SQLException e) { e.printStackTrace(); }
    }
}
