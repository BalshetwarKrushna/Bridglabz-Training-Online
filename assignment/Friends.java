import java.util.Scanner;

public class Friends {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] names = {"Amar", "Akbar", "Anthony"};
        int[] age = new int[names.length];
        double[] height = new double[names.length];

        for (int i = 0; i < names.length; i++) {
            System.out.println("Enter age and height in cm for " + names[i]);
            age[i] = readAge(input);
            height[i] = readPositive(input);
        }

        int youngest = age[0];
        double tallest = height[0];
        for (int i = 1; i < names.length; i++) {
            if (age[i] < youngest) {
                youngest = age[i];
            }
            if (height[i] > tallest) {
                tallest = height[i];
            }
        }

        // Print all names in case of a tie.
        for (int i = 0; i < names.length; i++) {
            if (age[i] == youngest) {
                System.out.println("Youngest: " + names[i]);
            }
            if (height[i] == tallest) {
                System.out.println("Tallest: " + names[i]);
            }
        }
        input.close();
    }

    static int readAge(Scanner input) {
        while (true) {
            if (!input.hasNext()) {
                System.out.println("Missing input.");
                System.exit(1);
            }
            if (input.hasNextInt()) {
                int value = input.nextInt();
                if (value > 0) {
                    return value;
                }
            } else {
                input.next();
            }
            System.out.println("Enter a positive whole number:");
        }
    }

    static double readPositive(Scanner input) {
        while (true) {
            if (!input.hasNext()) {
                System.out.println("Missing input.");
                System.exit(1);
            }
            if (input.hasNextDouble()) {
                double value = input.nextDouble();
                if (Double.isFinite(value) && value > 0) {
                    return value;
                }
            } else {
                input.next();
            }
            System.out.println("Enter a positive number:");
        }
    }
}
