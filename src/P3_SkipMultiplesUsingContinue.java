/**
 * Level 2 - P3: Skip Multiples Printer Using Continue
 * Concepts covered: for loops, the modulus operator, continue, conditional skipping.
 *
 * A numbers-practice worksheet wants every number from 1 to 20 printed, except
 * multiples of 3, which should be silently skipped rather than shown as zero
 * or blank.
 */
public class P3_SkipMultiplesUsingContinue {

    static void printSkippingMultiplesOfThree() {
        for (int i = 1; i <= 20; i++) {
            if (i % 3 == 0) {
                continue; // skip multiples of 3, move straight to the next iteration
            }
            System.out.print(i + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        printSkippingMultiplesOfThree();
    }
}
