import java.util.Arrays;
import java.util.Scanner;

public class PositiveNumberSum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Stop when the array fills or a non-positive value is entered.
        final int capacity = 10;
        double[] values = new double[capacity];
        int count = 0;
        System.out.println("Enter up to " + capacity + " numbers. Use 0 or a negative number to stop.");
        while (true) {
            if (!input.hasNextDouble()) {
                System.err.println("Invalid or missing input. Enter a decimal number.");
                input.close();
                return;
            }
            double value = input.nextDouble();
            if (!Double.isFinite(value)) {
                System.err.println("Enter a finite number.");
                input.close();
                return;
            }
            if (value <= 0) {
                break;
            }
            values[count++] = value;
            if (count == values.length) {
                break;
            }
        }

        // Sum and display only the occupied entries.
        double total = 0.0;
        for (int i = 0; i < count; i++) {
            total += values[i];
        }
        if (!Double.isFinite(total)) {
            System.err.println("Total is too large.");
            input.close();
            return;
        }
        System.out.println("Numbers: " + Arrays.toString(Arrays.copyOf(values, count)));
        System.out.println("Total: " + total);
        input.close();
    }
}
