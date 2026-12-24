/*
 * Program: Text analyzer
 * Name: Merva
 */

import java.util.Scanner;

public class Task5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Text: ");
        String text = sc.nextLine();

        int vowels = 0, consonants = 0;
        int digits = 0, spaces = 0;

        String lower = text.toLowerCase();

        for (int i = 0; i < text.length(); i++) {
            char ch = lower.charAt(i);

            if ("aeiou".indexOf(ch) != -1) {
                vowels++;
            } else if (ch >= 'a' && ch <= 'z') {
                consonants++;
            } else if (Character.isDigit(ch)) {
                digits++;
            }

            if (ch == ' ') {
                spaces++;
            }
        }

        String[] words = text.trim().split("\\s+");
        String longest = "";

        for (String word : words) {
            if (word.length() > longest.length()) {
                longest = word;
            }
        }

        System.out.println("Words: " + words.length);
        System.out.println("Vowels: " + vowels);
        System.out.println("Consonants: " + consonants);
        System.out.println("Digits: " + digits);
        System.out.println("Spaces: " + spaces);
        System.out.println("Longest word: " + longest);

        sc.close();
    }
}
