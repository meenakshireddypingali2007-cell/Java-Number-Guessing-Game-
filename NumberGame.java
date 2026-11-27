
import java.util.Random;
import java.util.Scanner;

public class NumberGame {

    public static void main(String[] args) {

        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        int generatedNumber = random.nextInt(100) + 1;
        int guess = 0;
        int attempts = 0;

        System.out.println("===== NUMBER GUESSING GAME =====");
        System.out.println("Guess a number between 1 and 100!");

        while (guess != generatedNumber) {

            System.out.print("Enter your guess: ");

            if (scanner.hasNextInt()) {
                guess = scanner.nextInt();

                if (guess < 1 || guess > 100) {
                    System.out.println("Please enter a number between 1 and 100.");
                    continue;
                }

                attempts++;

                if (guess > generatedNumber) {
                    System.out.println("Too High! Try Again.");
                } else if (guess < generatedNumber) {
                    System.out.println("Too Low! Try Again.");
                } else {
                    System.out.println("Correct! Congratulations!");
                    System.out.println("You guessed the number in " + attempts + " attempts.");
                }

            } else {
                System.out.println("Invalid input! Please enter a number.");
                scanner.next();
            }
        }

        scanner.close();
    }
}
