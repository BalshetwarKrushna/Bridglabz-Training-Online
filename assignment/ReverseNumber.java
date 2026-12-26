import java.util.Scanner;

public class ReverseNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a whole number: ");
        if (!input.hasNext("[0-9]+")) {
            System.out.println("Invalid number.");
            return;
        }
        String number = input.next();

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
