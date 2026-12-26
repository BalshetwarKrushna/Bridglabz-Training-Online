import java.util.Scanner;

public class MultiplicationTable {
    public static void main(String[] args) {
        // Read and validate numeric input, then close the scanner automatically.
        try (Scanner input = new Scanner(System.in)) {
            // Read the number and reserve one entry per multiplier.
            System.out.print("Enter an integer: ");
            int number = input.nextInt();
            final int start = 1;
            final int end = 10;
            int[] multiplicationResult = new int[end - start + 1];

            // Save each product and check for integer overflow.
            for (int i = 0; i < multiplicationResult.length; i++) {
                int multiplier = start + i;
                multiplicationResult[i] = Math.multiplyExact(number, multiplier);
            }

            // Print the stored products in order.
            for (int i = 0; i < multiplicationResult.length; i++) {
                int multiplier = start + i;
                System.out.println(number + " * " + multiplier + " = " + multiplicationResult[i]);
            }
        } catch (java.util.NoSuchElementException error) {
            System.err.println("Invalid or missing input. Enter a whole number.");
        } catch (ArithmeticException error) {
            System.err.println("The result is too large. Use smaller values.");
        }
    }
}
