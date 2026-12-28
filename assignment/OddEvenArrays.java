import java.util.Scanner;

public class OddEvenArrays {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Validate the upper limit before allocating arrays.
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();
        if (number <= 0) {
            System.err.println("Invalid input. Enter a positive integer.");
            input.close();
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
        System.out.print("Odd: [");
        for (int i = 0; i < oddCount; i++) {
            if (i > 0) {
                System.out.print(", ");
            }
            System.out.print(odd[i]);
        }
        System.out.println("]");
        System.out.print("Even: [");
        for (int i = 0; i < evenCount; i++) {
            if (i > 0) {
                System.out.print(", ");
            }
            System.out.print(even[i]);
        }
        System.out.println("]");
        input.close();
    }
}
