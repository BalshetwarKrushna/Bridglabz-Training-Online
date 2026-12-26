import java.util.Scanner;

public class DynamicLargestDigits {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a whole number: ");
        String number = input.next();
        for (int i = 0; i < number.length(); i++) {
            char digit = number.charAt(i);
            if (digit < '0' || digit > '9') {
                System.out.println("Invalid number.");
                return;
            }
        }

        int maxDigit = 10;
        int[] digits = new int[maxDigit];
        int index = 0;

        // Read digits from right to left.
        for (int i = number.length() - 1; i >= 0; i--) {
            if (index == maxDigit) {
                maxDigit += 10;
                int[] temp = new int[maxDigit];
                for (int j = 0; j < digits.length; j++) {
                    temp[j] = digits[j];
                }
                digits = temp;
            }
            digits[index] = number.charAt(i) - '0';
            index++;
        }

        // Use -1 so that zero can be a valid second digit.
        int largest = -1;
        int second = -1;
        for (int i = 0; i < index; i++) {
            if (digits[i] > largest) {
                second = largest;
                largest = digits[i];
            } else if (digits[i] < largest && digits[i] > second) {
                second = digits[i];
            }
        }
        System.out.println("Largest digit: " + largest);
        if (second == -1) {
            System.out.println("No second distinct digit.");
        } else {
            System.out.println("Second largest digit: " + second);
        }
        input.close();
    }
}
