import java.util.Scanner;
import java.util.Random;
class GuessNumber{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        char playAgain;
        do {
            int number = rand.nextInt(100) + 1;
            int guess = 0;
            int tries = 0;
            System.out.println("\nGuess a number between 1 and 100");
            while (guess != number) {
                System.out.print("Enter your guess: ");
                guess = sc.nextInt();
                tries++;
                if (guess > number) {
                    System.out.println("Too high!");
                } else if (guess < number) {
                    System.out.println("Too low!");
                } else {
                    System.out.println("Correct!");
                    System.out.println("You guessed the number in " + tries + " tries.");
                }
            }
            System.out.print("Do you want to play again? (y/n): ");
            playAgain = sc.next().charAt(0);
        } while (playAgain == 'y' || playAgain == 'Y');
        System.out.println("Thanks for playing!");
        sc.close();
    }
}