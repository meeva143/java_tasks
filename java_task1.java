/*
 * Program: Celsius temperaturunu Fahrenheit-a cevirib cedvel cap edir.
 * Name: Merva
 */

public class Task1 {

    public static double toFahrenheit(double c) {
        return c * 9 / 5 + 32;
    }

    public static void main(String[] args) {

        System.out.printf("%5s %8s%n", "C", "F");

        for (int c = -20; c <= 40; c += 5) {
            double f = toFahrenheit(c);
            System.out.printf("%5d %8.1f%n", c, f);
        }
    }
}
