import java.util.Scanner;

public class EmployeeBonus {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        final int employees = 10;
        double[] salary = new double[employees];
        double[] years = new double[employees];
        double[] bonus = new double[employees];
        double[] newSalary = new double[employees];

        for (int i = 0; i < salary.length; i++) {
            System.out.println("Employee " + (i + 1) + " - enter salary and years of service:");
            salary[i] = readValue(input);
            years[i] = readValue(input);

            if (salary[i] <= 0 || years[i] < 0) {
                System.out.println("Invalid salary or years. Enter both again.");
                i--;
            }
        }

        double totalSalary = 0;
        double totalBonus = 0;
        double totalNewSalary = 0;

        System.out.println("Employee   Old salary   Bonus   New salary");
        for (int i = 0; i < salary.length; i++) {
            // Five years or less earns 2%.
            double rate = 0.02;
            if (years[i] > 5) {
                rate = 0.05;
            }
            bonus[i] = salary[i] * rate;
            newSalary[i] = salary[i] + bonus[i];

            totalSalary += salary[i];
            totalBonus += bonus[i];
            totalNewSalary += newSalary[i];
            System.out.printf("%d  %.2f  %.2f  %.2f%n", i + 1, salary[i], bonus[i], newSalary[i]);
        }
        System.out.printf("Total old salary: %.2f%n", totalSalary);
        System.out.printf("Total bonus: %.2f%n", totalBonus);
        System.out.printf("Total new salary: %.2f%n", totalNewSalary);
        input.close();
    }

    static double readValue(Scanner input) {
        while (true) {
            if (!input.hasNext()) {
                System.out.println("Missing input.");
                System.exit(1);
            }
            if (input.hasNextDouble()) {
                double value = input.nextDouble();
                if (Double.isFinite(value)) {
                    return value;
                }
            } else {
                input.next();
            }
            System.out.println("Enter a valid number:");
        }
    }
}
