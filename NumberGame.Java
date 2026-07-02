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
        System.out.println("Maine 1 se 100 ke beech ek number socha hai.");
        System.out.println("Guess karo! 🧠");

        while (userGuess != numberToGuess) {
            System.out.print("Tera guess: ");
            userGuess = sc.nextInt();
            attempts++;

            if (userGuess < numberToGuess) {
                System.out.println("Galat! Mera number usse bada hai 📈");
            } 
            else if (userGuess > numberToGuess) {
                System.out.println("Galat! Mera number usse chhota hai 📉");
            }
        }
        
        System.out.println("Sahi pakde! 🎉 Number tha: " + numberToGuess);
        System.out.println("Tu " + attempts + " attempts mein jeet gayi!");
        sc.close();
    }
}