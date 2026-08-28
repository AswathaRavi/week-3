import java.util.Scanner;

/**
 * Level 1 - P5: Day Name From Number
 * Concepts covered: switch statement, case labels, break, the default case.
 *
 * A campus timetable app stores each weekday as a number (1 = Monday ... 7 = Sunday)
 * internally, but needs to display the actual day name to students.
 */
public class P1_DayNameFromNumber {

    static void printDayName(int dayNumber) {
        switch (dayNumber) {
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            case 4:
                System.out.println("Thursday");
                break;
            case 5:
                System.out.println("Friday");
                break;
            case 6:
                System.out.println("Saturday");
                break;
            case 7:
                System.out.println("Sunday");
                break;
            default:
                System.out.println("Invalid day number");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a day number (1-7): ");
        int dayNumber = sc.nextInt();
        printDayName(dayNumber);
        sc.close();
    }
}
