import java.util.Scanner;

public class FizzBuzz {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Validate the upper limit before allocating arrays.
        System.out.print("Enter a positive integer: ");
        if (!input.hasNextInt()) {
            System.err.println("Invalid or missing input. Enter a whole number.");
            input.close();
            return;
        }
        int number = input.nextInt();
        if (number <= 0) {
            System.err.println("Invalid input. Enter a positive integer.");
            input.close();
            return;
        }

        // Convert zero-based indexes to positions starting at one.
        final int fizz = 3;
        final int buzz = 5;
        String[] results = new String[number];
        for (int i = 0; i < results.length; i++) {
            int position = i + 1;

            // Test common multiples before individual multiples.
            if (position % fizz == 0 && position % buzz == 0) {
                results[i] = "FizzBuzz";
            } else if (position % fizz == 0) {
                results[i] = "Fizz";
            } else if (position % buzz == 0) {
                results[i] = "Buzz";
            } else {
                results[i] = String.valueOf(position);
            }
        }

        // Display the stored result for each position.
        for (int i = 0; i < results.length; i++) {
            int position = i + 1;
            System.out.println("Position " + position + " = " + results[i]);
        }
        input.close();
    }
}
