import java.util.Scanner;

public class TeamBMI {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of people: ");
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
            weight[i] = input.nextDouble();
            while (weight[i] <= 0) {
                System.out.print("Enter a positive value: ");
                weight[i] = input.nextDouble();
            }

            height[i] = input.nextDouble();
            while (height[i] <= 0) {
                System.out.print("Enter a positive value: ");
                height[i] = input.nextDouble();
            }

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
}
