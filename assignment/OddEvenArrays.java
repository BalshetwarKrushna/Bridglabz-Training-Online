import java.util.Arrays;
import java.util.Scanner;

public class OddEvenArrays {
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

            // Keep separate counters for the two arrays.
            int size = number / 2 + 1;
            int[] odd = new int[size];
            int[] even = new int[size];
            int oddCount = 0;
            int evenCount = 0;

            // Include the upper limit in the appropriate array.
            for (int i = 0; i < number; i++) {
                int value = i + 1;
                if (value % 2 == 0) {
                    even[evenCount++] = value;
                } else {
                    odd[oddCount++] = value;
                }
            }

            // Omit unused slots when printing.
            System.out.println("Odd: " + Arrays.toString(Arrays.copyOf(odd, oddCount)));
            System.out.println("Even: " + Arrays.toString(Arrays.copyOf(even, evenCount)));
        } catch (java.util.NoSuchElementException error) {
            System.err.println("Invalid or missing input. Enter a whole number.");
        }
    }
}
