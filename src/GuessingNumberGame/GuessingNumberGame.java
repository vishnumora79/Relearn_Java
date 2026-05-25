package GuessingNumberGame;

import java.util.Scanner;

public class GuessingNumberGame {

    public static void guessingNumberGame() {
        Scanner sc = new Scanner(System.in);
        // Generate a random number between 1 and 100
        int number = 1 + (int) (Math.random() * 100);

        // Number of attempts
        int K = 5;

        System.out.println("A number is chosen between 1 and 100.");
        System.out.println("You have " + K + " attempts to guess the correct number.");

        // Loop for K attempts
        for(int i = 0; i < K; i++) {
            System.out.println("Guess a number: ");
            int guess = sc.nextInt();

            if(guess == number) {
                System.out.println("Congratulations! you guessed the correct number.");
                sc.close();
                return;
            } else if(guess < number) {
                System.out.println("You guessed it wrong. \n Clue: The number is greater than " + guess);
            } else {
                System.out.println("You guessed it wrong. \n Clue: The number is less than " + guess);
            }
        }

        System.out.println("You've exhausted all attempts. The correct number was: " + number);
        sc.close();
    }

    public static void main(String[] args) {
        guessingNumberGame();
    }
}
