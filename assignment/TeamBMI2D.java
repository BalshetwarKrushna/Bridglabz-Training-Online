import java.util.Scanner;

public class TeamBMI2D {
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

        // Columns: weight in kg, height in metres, BMI
        double[][] personData = new double[n][3];
        String[] status = new String[n];

        for (int i = 0; i < n; i++) {
            System.out.println("Person " + (i + 1) + " - enter weight in kg and height in metres:");
            personData[i][0] = readPositive(input);
            personData[i][1] = readPositive(input);
            personData[i][2] = personData[i][0] / (personData[i][1] * personData[i][1]);

            // Adult BMI categories
            if (personData[i][2] < 18.5) {
                status[i] = "Underweight";
            } else if (personData[i][2] < 25) {
                status[i] = "Healthy weight";
            } else if (personData[i][2] < 30) {
                status[i] = "Overweight";
            } else {
                status[i] = "Obesity";
            }
        }

        System.out.println("Person  Height(m)  Weight(kg)  BMI  Status");
        for (int i = 0; i < status.length; i++) {
            System.out.printf("%d  %.2f  %.2f  %.2f  %s%n",
                    i + 1, personData[i][1], personData[i][0], personData[i][2], status[i]);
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
