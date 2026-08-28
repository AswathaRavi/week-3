import java.util.Scanner;

/**
 * Level 2 - P1: Grade Classifier With Logical Operators
 * Concepts covered: Logical AND (&&), boolean expressions, if / else if / else,
 * combining multiple conditions.
 *
 * The STEP progress sheet needs a grade band that also checks attendance
 * eligibility together with the marks - a student only gets a real letter
 * grade if they also cleared the minimum 75% attendance bar; otherwise
 * they're marked "Detained" regardless of marks.
 */
public class P2_GradeClassifier {

    static void classifyWithAttendance(int marks, int attendance) {
        boolean isEligible = (attendance >= 75) && (marks >= 40);

        if (!isEligible) {
            System.out.println("Detained");
        } else if (marks >= 90) {
            System.out.println("Grade: A");
        } else if (marks >= 75) {
            System.out.println("Grade: B");
        } else if (marks >= 60) {
            System.out.println("Grade: C");
        } else {
            System.out.println("Grade: D");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter marks (0-100): ");
        int marks = sc.nextInt();
        System.out.print("Enter attendance percentage (0-100): ");
        int attendance = sc.nextInt();
        classifyWithAttendance(marks, attendance);
        sc.close();
    }
}
