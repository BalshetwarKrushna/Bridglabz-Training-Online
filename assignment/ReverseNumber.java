import java.util.Scanner;

public class ReverseNumber {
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

        int count = number.length();
        int[] digits = new int[count];
        for (int i = 0; i < digits.length; i++) {
            digits[i] = number.charAt(i) - '0';
        }

        int[] reverse = new int[count];
        for (int i = 0; i < reverse.length; i++) {
            reverse[i] = digits[count - 1 - i];
        }

        System.out.print("Reversed number: ");
        for (int digit : reverse) {
            System.out.print(digit);
        }
        System.out.println();
        input.close();
    }
}
