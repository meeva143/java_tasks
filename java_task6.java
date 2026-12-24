/*
 * Program: Prime factorization
 * Name: Merva
 */

import java.util.Scanner;
import java.util.Arrays;

public class Task6 {

    public static boolean isPrime(int n) {
        if (n < 2) return false;

        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }

        return true;
    }

    public static int[] primeFactors(int n) {
        int[] factors = new int[32];
        int count = 0;

        for (int i = 2; i <= n; i++) {
            while (n % i == 0) {
                factors[count] = i;
                count++;
                n /= i;
            }
        }

        return Arrays.copyOf(factors, count);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Number: ");
        int n = sc.nextInt();

        if (n < 2) {
            System.out.println("Number must be at least 2.");
        } else {
            int[] factors = primeFactors(n);

            for (int i = 0; i < factors.length; i++) {
                if (i > 0) System.out.print(" x ");
                System.out.print(factors[i]);
            }

            System.out.println();
        }

        sc.close();
    }
}
