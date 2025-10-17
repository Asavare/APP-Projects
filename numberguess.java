import java.util.*;

public class NumberGuess {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        int number = rand.nextInt(100) + 1;
        int attempts = 0;
        System.out.println("Guess a number between 1 and 100");
        while (true) {
            System.out.print("Enter your guess: ");
            int guess = sc.nextInt();
            attempts++;
            if (guess == number) {
                System.out.println("Correct! You guessed it in " + attempts + " attempts.");
                break;
            } else if (guess > number)
                System.out.println("Too high!");
            else
                System.out.println("Too low!");
        }
    }
}
