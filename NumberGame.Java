import java.util.Random;
import java.util.Scanner;

public class NumberGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int numberToGuess = rand.nextInt(100) + 1;
        int userGuess = 0;
        int attempts = 0;

        System.out.println("=== Number Guessing Game ===");
        System.out.println("I have selected a number between 1 and 100.");
        System.out.println("Take a guess! 🧠");

        while (userGuess != numberToGuess) {
            System.out.print("Enter your guess: ");
            userGuess = sc.nextInt();
            attempts++;

            if (userGuess < numberToGuess) {
                System.out.println("Too low! The number is higher 📈");
            } 
            else if (userGuess > numberToGuess) {
                System.out.println("To high ! The number is lower📉");
            }
        }
        
        System.out.println("correct! 🎉 The number was: " + numberToGuess);
        System.out.println("You took " + attempts + " attempts to guess it!");
        sc.close();
    }
}
