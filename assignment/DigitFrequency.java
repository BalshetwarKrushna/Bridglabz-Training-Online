import java.util.Scanner;

public class DigitFrequency {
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

        int[] frequency = new int[10];
        for (int digit : digits) {
            frequency[digit]++;
        }

        System.out.println("Digit   Frequency");
        for (int i = 0; i < frequency.length; i++) {
            System.out.println(i + " : " + frequency[i]);
        }
        input.close();
    }
}
