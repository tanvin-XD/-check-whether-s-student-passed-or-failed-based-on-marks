
import java.util.Scanner;

public class StudentResult {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int marks;

        System.out.print("Enter student's marks: ");
        marks = input.nextInt();

        if (marks >= 33) {
            System.out.println("Student has Passed.");
        }
        else {
            System.out.println("Student has Failed.");
        }

        input.close();
    }
}
