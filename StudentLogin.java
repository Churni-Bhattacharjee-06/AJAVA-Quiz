import java.sql.*;
import java.util.Scanner;

public class StudentLogin {
    public static int login() throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Roll No: ");
        int roll = sc.nextInt();
        System.out.print("Enter Password: ");
        String pass = sc.next();

        Connection con = DBConnection.getConnection();
        PreparedStatement ps =
                con.prepareStatement("SELECT * FROM student WHERE rollno=? AND password=?");
        ps.setInt(1, roll);
        ps.setString(2, pass);

        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            System.out.println("Login Successful\n");
            return roll;
        } else {
            System.out.println("Invalid Login");
            System.exit(0);
        }
        return 0;
    }
}
