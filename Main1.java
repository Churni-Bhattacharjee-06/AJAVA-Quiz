public class Main1{
    public static void main(String[] args) throws Exception {

        // Student → Roll no + Password
        int roll = StudentLogin.login();

        // Questions → Insert answers
        int marks = Quiz.startQuiz();

        // Result → Marks
        Result.saveResult(roll, marks);
    }
}
