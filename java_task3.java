/*
 * Program: Number guessing game
 * Name: Merva
 */

import java.util.Scanner;
import java.util.Random;

public class Task3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int number = random.nextInt(50) + 1;
        int tries = 6;
        boolean won = false;

        while (tries > 0 && !won) {
            System.out.print("Guess (1-50): ");
            int guess = sc.nextInt();

            if (guess < 1 || guess > 50) {
                System.out.println("Invalid guess. Try 1-50.");
                continue;
            }

            tries--;

            if (guess == number) {
                won = true;
                System.out.println("Correct! Tries used: " + (6 - tries));
            } else if (guess < number) {
                System.out.println("Higher. " + tries + " tries left.");
            } else {
                System.out.println("Lower. " + tries + " tries left.");
            }
        }

        if (!won) {
            System.out.println("You lost. Number was " + number);
        }

        sc.close();
    }
}
