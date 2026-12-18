
package Day9;

import java.util.Scanner;

public class exercise6 {

    static Scanner sc = new Scanner(System.in);
    static String secretWord = "harry";

    static void displayWelcome() {
        System.out.println("Welcome Guessing Word");
        System.out.println("Guess the secret word");
        System.out.println("You have 3 attempts");
    }

    static boolean checkGuess(String guess) {
        if (guess.equals(secretWord)) {
            return true;
        } else {
            return false;
        }
    }

    static void displayHint(int attempt) {
        if (attempt == 1) {
            System.out.println("Hint 1: It is a programming language");
        } else if (attempt == 2) {
            System.out.println("Hint 2: It has 5 letters");
        } else if (attempt == 3) {
            System.out.println("Hint 3: First letter starts with H");
        }
    }

    static void startGame() {
        boolean won = false;

        for (int i = 1; i <= 3; i++) {
            displayHint(i);

            System.out.println("Enter your guess:");
            String guess = sc.nextLine();

            if (checkGuess(guess)) {
                System.out.println("You Won!");
                won = true;
                break;
            } else {
                System.out.println("Wrong guess");
            }
        }

        if (!won) {
            System.out.println("You Lost!");
            System.out.println("Secret word: " + secretWord);
        }
    }

    public static void main(String[] args) {
        displayWelcome();
        startGame();
    }
}
