/*
 * Program: Password strength checker
 * Name: Merva
 */

import java.util.Scanner;

public class Task2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Password: ");
        String password = sc.nextLine();

        int score = 0;

        boolean hasUpper = false;
        boolean hasLower = false;
        boolean hasDigit = false;
        boolean hasSymbol = false;

        if (password.length() >= 8) {
            score++;
        }

        for (int i = 0; i < password.length(); i++) {
            char ch = password.charAt(i);

            if (Character.isUpperCase(ch)) {
                hasUpper = true;
            }

            if (Character.isLowerCase(ch)) {
                hasLower = true;
            }

            if (Character.isDigit(ch)) {
                hasDigit = true;
            }

            if (!Character.isLetterOrDigit(ch)) {
                hasSymbol = true;
            }
        }

        if (hasUpper) {
            score++;
        }

        if (hasLower) {
            score++;
        }

        if (hasDigit) {
            score++;
        }

        if (hasSymbol) {
            score++;
        }

        String strength;

        if (score <= 2) {
            strength = "Weak";
        } else if (score <= 4) {
            strength = "Medium";
        } else {
            strength = "Strong";
        }

        System.out.println("Score: " + score + "/5 -> " + strength);

        System.out.print("Missing: ");
        boolean missing = false;

        if (password.length() < 8) {
            System.out.print("at least 8 characters");
            missing = true;
        }

        if (!hasUpper) {
            if (missing) System.out.print(", ");
            System.out.print("uppercase letter");
            missing = true;
        }

        if (!hasLower) {
            if (missing) System.out.print(", ");
            System.out.print("lowercase letter");
            missing = true;
        }

        if (!hasDigit) {
            if (missing) System.out.print(", ");
            System.out.print("digit");
            missing = true;
        }

        if (!hasSymbol) {
            if (missing) System.out.print(", ");
            System.out.print("symbol");
            missing = true;
        }

        if (!missing) {
            System.out.print("None");
        }

        System.out.println();

        sc.close();
    }
}
