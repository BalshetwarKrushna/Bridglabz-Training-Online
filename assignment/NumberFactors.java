import java.util.Arrays;
import java.util.Scanner;

public class NumberFactors {
    public static void main(String[] args) {
        // Read and validate numeric input, then close the scanner automatically.
        try (Scanner input = new Scanner(System.in)) {
            // Validate the upper limit before allocating arrays.
            System.out.print("Enter a positive integer: ");
            int number = input.nextInt();
            if (number <= 0) {
                System.err.println("Invalid input. Enter a positive integer.");
                return;
            }

            // Start with space for ten factors.
            int maxFactor = 10;
            int[] factors = new int[maxFactor];
            int count = 0;

            // Test each possible divisor in ascending order.
            for (int i = 0; i < number; i++) {
                int divisor = i + 1;
                if (number % divisor != 0) {
                    continue;
                }

                // Double the array when all current slots are occupied.
                if (count == factors.length) {
                    maxFactor *= 2;
                    int[] temp = new int[maxFactor];
                    for (int j = 0; j < factors.length; j++) {
                        temp[j] = factors[j];
                    }
                    factors = temp;
                }
                factors[count++] = divisor;
            }

            // Display only the factors found.
            System.out.println("Factors: " + Arrays.toString(Arrays.copyOf(factors, count)));
        } catch (java.util.NoSuchElementException error) {
            System.err.println("Invalid or missing input. Enter a whole number.");
        }
    }
}
