import java.util.Scanner;

/**
 * Level 3 - P1: Number Pyramid Pattern Printer
 * Concepts covered: Nested for loops, outer/inner loop counters, pattern printing.
 *
 * A classroom whiteboard exercise on nested loops asks students to reproduce
 * a simple numeric pyramid, one row taller than the last.
 */
public class P4_NumberPyramidPattern {

    static void printNumberPyramid(int n) {
        for (int row = 1; row <= n; row++) {          // outer loop: one pass per row
            for (int col = 1; col <= row; col++) {     // inner loop: print row number, 'row' times
                System.out.print(row + " ");
            }
            System.out.println();                      // move to a new line after each row
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of rows: ");
        int n = sc.nextInt();
        printNumberPyramid(n);
        sc.close();
    }
}
