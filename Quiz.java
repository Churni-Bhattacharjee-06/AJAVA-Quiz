import java.sql.*;
import java.util.Scanner;

public class Quiz {
    public static int startQuiz() throws Exception {
        Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM questions");

        Scanner sc = new Scanner(System.in);
        int score = 0;

        while (rs.next()) {
            System.out.println(rs.getString("question"));
            System.out.println("1. " + rs.getString("option1"));
            System.out.println("2. " + rs.getString("option2"));
            System.out.println("3. " + rs.getString("option3"));
            System.out.println("4. " + rs.getString("option4"));

            System.out.print("Your Answer: ");
            int ans = sc.nextInt();

            if (ans == rs.getInt("answer")) {
                score++;
            }
            System.out.println();
        }
        return score;
    }
}
