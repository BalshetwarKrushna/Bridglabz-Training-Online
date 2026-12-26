import java.util.Scanner;

public class TeamBMI {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of people: ");
        if (!input.hasNextInt()) {
            System.out.println("Enter a positive whole number.");
            return;
        }
        int n = input.nextInt();
        if (n <= 0) {
            System.out.println("Count must be positive.");
            return;
        }

        double[] weight = new double[n];
        double[] height = new double[n];
        double[] bmi = new double[n];
        String[] status = new String[n];

        for (int i = 0; i < n; i++) {
            System.out.println("Person " + (i + 1) + " - enter weight in kg and height in metres:");
            weight[i] = readPositive(input);
            height[i] = readPositive(input);
            bmi[i] = weight[i] / (height[i] * height[i]);

            // Adult BMI categories
            if (bmi[i] < 18.5) {
                status[i] = "Underweight";
            } else if (bmi[i] < 25) {
                status[i] = "Healthy weight";
            } else if (bmi[i] < 30) {
                status[i] = "Overweight";
            } else {
                status[i] = "Obesity";
            }
        }

        System.out.println("Person  Height(m)  Weight(kg)  BMI  Status");
        for (int i = 0; i < status.length; i++) {
            System.out.printf("%d  %.2f  %.2f  %.2f  %s%n",
                    i + 1, height[i], weight[i], bmi[i], status[i]);
        }
        input.close();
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
