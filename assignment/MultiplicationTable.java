import java.util.Scanner;

public class MultiplicationTable {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read the number and reserve one entry per multiplier.
        System.out.print("Enter an integer: ");
        if (!input.hasNextInt()) {
            System.err.println("Invalid or missing input. Enter a whole number.");
            input.close();
            return;
        }
        int number = input.nextInt();
        final int start = 1;
        final int end = 10;
        int[] multiplicationResult = new int[end - start + 1];

        // Save each product and check for integer overflow.
        for (int i = 0; i < multiplicationResult.length; i++) {
            int multiplier = start + i;
            long product = (long) number * multiplier;
            if (product > Integer.MAX_VALUE || product < Integer.MIN_VALUE) {
                System.err.println("The result is too large. Use smaller values.");
                input.close();
                return;
            }
            multiplicationResult[i] = (int) product;
        }

        // Print the stored products in order.
        for (int i = 0; i < multiplicationResult.length; i++) {
            int multiplier = start + i;
            System.out.println(number + " * " + multiplier + " = " + multiplicationResult[i]);
        }
        input.close();
    }
}
