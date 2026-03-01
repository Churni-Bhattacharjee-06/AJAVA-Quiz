import java.sql.Connection;
import java.sql.PreparedStatement;

public class Result {
    public static void saveResult(int roll, int marks) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps =
                con.prepareStatement("INSERT INTO result VALUES (?,?)");
        ps.setInt(1, roll);
        ps.setInt(2, marks);
        ps.executeUpdate();

        System.out.println("Result Saved");
        System.out.println("Marks = " + marks);
    }
}
