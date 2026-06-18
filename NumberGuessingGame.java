import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int secretNumber = random.nextInt(100) + 1;
        int maxAttempts = 5;
        int score = 0;

        System.out.println("===== NUMBER GUESSING GAME =====");
        System.out.println("Guess a number between 1 and 100");
        System.out.println("You have " + maxAttempts + " attempts.");

        for (int attempt = 1; attempt <= maxAttempts; attempt++) {

            System.out.print("Enter your guess: ");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid input! Please enter a number.");
                sc.next();
                attempt--;
                continue;
            }

            int guess = sc.nextInt();

            if (guess == secretNumber) {
                System.out.println("Congratulations! You guessed the number.");
                score = (maxAttempts - attempt + 1) * 10;
                System.out.println("Your Score: " + score);
                sc.close();
                return;
            } else if (guess < secretNumber) {
                System.out.println("Too Low!");
            } else {
                System.out.println("Too High!");
            }

            System.out.println("Attempts Left: " + (maxAttempts - attempt));
        }

        System.out.println("Game Over!");
        System.out.println("The correct number was: " + secretNumber);
        System.out.println("Your Score: " + score);

        sc.close();
    }
}
