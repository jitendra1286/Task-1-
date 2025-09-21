import java.util.Random;
import java.util.Scanner;


public class NumberGussinggame{

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        

        Random rand = new Random();


        int totalScore = 0;
        boolean playAgain = true;

        System.out.println("===Welcome to the Number Gussing game ===");

        while (playAgain) {
            int randomNumber = rand.nextInt(100) + 1 ; //to 100
            int attempts = 0;
            int maxAttempts = 7;
            boolean guessedCorrectly = false;


            System.out.println("\nI have picked a number between 1 and 100. ");
            System.out.println("you have" + maxAttempts + " attempts to guess it.");

            while (attempts < maxAttempts ) {
                System.out.println("Enter your guess: ");
                int guess = sc.nextInt();
                attempts++;


                if (guess == randomNumber) {
                    System.out.println("🎉 Correct! You guessed the number in \" + attempts + \" attempts.");
                    guessedCorrectly = true;
                    totalScore++;
                    break;
                } else if (guess < randomNumber) {
                    System.out.println("Too low! Try Again");
                } else {
                    System.out.println("Too high! Try Again.");
                }

            }
             if (! guessedCorrectly) {
                System.out.println("❌ Sorry, you're out of attempts. The number was: " + randomNumber);
             }
             System.out.println("your current Score (rounds Won):" + totalScore);

             System.out.println("Do you want to play another round?  (yes/no): ");
             String choice = sc.next().toLowerCase();
             if(!choice.equals("yes")) {
                playAgain = false;

             }
        }
        System.out.println("\nThanks for playing! Your total rounds won: " + totalScore);
        sc.close();

    }
}