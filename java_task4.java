/*
 * Program: Shopping cart receipt
 * Name: Merva
 */

public class Task4 {
    public static void main(String[] args) {

        String[] items = {"Notebook", "Backpack", "Pen", "Book", "Pencil"};
        double[] prices = {3.50, 45.00, 2.00, 20.00, 1.00};
        int[] quantities = {4, 1, 5, 2, 3};

        double subtotal = 0;

        System.out.printf("%-12s %8s %5s %8s%n",
                "Item", "Price", "Qty", "Total");

        for (int i = 0; i < items.length; i++) {
            double lineTotal = prices[i] * quantities[i];
            subtotal += lineTotal;

            System.out.printf("%-12s %8.2f %5d %8.2f%n",
                    items[i], prices[i], quantities[i], lineTotal);
        }

        double discount = 0;

        if (subtotal > 100) {
            discount = subtotal * 0.10;
        }

        double total = subtotal - discount;

        System.out.printf("Subtotal: %.2f%n", subtotal);
        System.out.printf("Discount (10%%): -%.2f%n", discount);
        System.out.printf("Total: %.2f%n", total);
    }
}
