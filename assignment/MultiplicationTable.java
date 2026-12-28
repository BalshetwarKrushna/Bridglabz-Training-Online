import java.util.Scanner;

public class MultiplicationTable {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read the number and reserve one entry per multiplier.
        System.out.print("Enter an integer: ");
        int number = input.nextInt();
        final int start = 1;
        final int end = 10;
        long[] multiplicationResult = new long[end - start + 1];

        // Store the products.
        for (int i = 0; i < multiplicationResult.length; i++) {
            int multiplier = start + i;
            multiplicationResult[i] = (long) number * multiplier;
        }

        // Print the stored products in order.
        for (int i = 0; i < multiplicationResult.length; i++) {
            int multiplier = start + i;
            System.out.println(number + " * " + multiplier + " = " + multiplicationResult[i]);
        }
        input.close();
    }
}
