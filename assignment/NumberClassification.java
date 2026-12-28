import java.util.Scanner;

public class NumberClassification {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read five integers into the array.
        final int count = 5;
        int[] numbers = new int[count];
        System.out.println("Enter " + numbers.length + " integers:");
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = input.nextInt();
        }

        // Check parity only for positive numbers.
        for (int number : numbers) {
            if (number > 0) {
                if (number % 2 == 0) {
                    System.out.println(number + " is positive and even");
                } else {
                    System.out.println(number + " is positive and odd");
                }
            } else if (number < 0) {
                System.out.println(number + " is negative");
            } else {
                System.out.println(number + " is zero");
            }
        }

        // Compare the two ends of the array.
        int first = numbers[0];
        int last = numbers[numbers.length - 1];
        if (first == last) {
            System.out.println("First and last are equal.");
        } else if (first > last) {
            System.out.println("First is greater than last.");
        } else {
            System.out.println("First is less than last.");
        }
        input.close();
    }
}
