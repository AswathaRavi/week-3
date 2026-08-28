/**
 * Level 3 - P5: Guess the Number Game
 * Concepts covered: while loops, if / else if / else, break, boolean-driven
 * loop conditions, combining every control-flow concept together.
 *
 * A lightweight orientation-day game: the system has already picked a secret
 * number, and the player keeps guessing until they get it right or run out
 * of a fixed number of tries, getting a "too high" / "too low" hint after
 * each wrong guess.
 */
public class P5_GuessTheNumberGame {

    static void guessTheNumber(int secretNumber, int maxTries, int[] guesses) {
        int tries = 0;
        boolean guessedCorrectly = false;

        while (tries < maxTries && tries < guesses.length && !guessedCorrectly) {
            int currentGuess = guesses[tries];

            if (currentGuess > secretNumber) {
                System.out.println("Too high");
            } else if (currentGuess < secretNumber) {
                System.out.println("Too low");
            } else {
                System.out.println("Correct! You guessed it");
                guessedCorrectly = true;
                break;
            }
            tries++;
        }

        if (!guessedCorrectly) {
            System.out.println("Out of tries \u2014 the number was " + secretNumber);
        }
    }

    public static void main(String[] args) {
        // Sample 1: secretNumber = 42, maxTries = 4, guesses = {20, 60, 42}
        System.out.println("Test case 1:");
        guessTheNumber(42, 4, new int[]{20, 60, 42});

        System.out.println();

        // Sample 2: secretNumber = 42, maxTries = 2, guesses = {10, 15}
        System.out.println("Test case 2:");
        guessTheNumber(42, 2, new int[]{10, 15});
    }
}
