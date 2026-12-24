/*
 * Program: Rock, Paper, Scissors
 * Name: Merva
 */
import java.util.Scanner;
import java.util.Random;

public class Task8 {

    public static int judge(char player, char computer) {
        return switch (player) {
            case 'r' -> switch (computer) {
                case 'r' -> 0;
                case 'p' -> -1;
                default -> 1;
            };
            case 'p' -> switch (computer) {
                case 'p' -> 0;
                case 's' -> -1;
                default -> 1;
            };
            default -> switch (computer) {
                case 's' -> 0;
                case 'r' -> -1;
                default -> 1;
            };
        };
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int playerWins = 0;
        int computerWins = 0;

        while (playerWins < 3 && computerWins < 3) {
            System.out.print("Your move (r/p/s): ");
            String input = sc.next().toLowerCase();

            if (input.length() != 1 ||
                "rps".indexOf(input.charAt(0)) == -1) {
                System.out.println("Invalid input. Enter r, p or s.");
                continue;
            }

            char player = input.charAt(0);
            char computer = "rps".charAt(random.nextInt(3));

            int result = judge(player, computer);

            if (result == 1) {
                playerWins++;
                System.out.print("You win the round. ");
            } else if (result == -1) {
                computerWins++;
                System.out.print("Computer wins the round. ");
            } else {
                System.out.print("Draw. ");
            }

            System.out.println("Computer chose " + computer
                    + ". Score " + playerWins + "-" + computerWins);
        }

        if (playerWins == 3) {
            System.out.println("You win the game!");
        } else {
            System.out.println("Computer wins the game!");
        }

        sc.close();
    }
}
