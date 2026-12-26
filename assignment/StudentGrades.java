import java.util.Scanner;

public class StudentGrades {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        if (!input.hasNextInt()) {
            System.out.println("Enter a positive whole number.");
            return;
        }
        int n = input.nextInt();
        if (n <= 0) {
            System.out.println("Count must be positive.");
            return;
        }

        int[] physics = new int[n];
        int[] chemistry = new int[n];
        int[] maths = new int[n];
        double[] percentage = new double[n];
        char[] grade = new char[n];

        for (int i = 0; i < n; i++) {
            System.out.println("Student " + (i + 1) + " - enter physics, chemistry and maths marks:");
            physics[i] = readMark(input);
            chemistry[i] = readMark(input);
            maths[i] = readMark(input);

            // Each subject is out of 100.
            int total = physics[i] + chemistry[i] + maths[i];
            percentage[i] = total / 3.0;

            if (percentage[i] >= 80) {
                grade[i] = 'A';
            } else if (percentage[i] >= 70) {
                grade[i] = 'B';
            } else if (percentage[i] >= 60) {
                grade[i] = 'C';
            } else if (percentage[i] >= 50) {
                grade[i] = 'D';
            } else if (percentage[i] >= 40) {
                grade[i] = 'E';
            } else {
                grade[i] = 'F';
            }
        }

        System.out.println("Student  Physics  Chemistry  Maths  Percentage  Grade");
        for (int i = 0; i < grade.length; i++) {
            System.out.printf("%d  %d  %d  %d  %.2f%%  %c%n",
                    i + 1, physics[i], chemistry[i], maths[i], percentage[i], grade[i]);
        }
        input.close();
    }

    static int readMark(Scanner input) {
        while (true) {
            if (!input.hasNext()) {
                System.out.println("Missing input.");
                System.exit(1);
            }
            if (input.hasNextInt()) {
                int value = input.nextInt();
                if (value >= 0 && value <= 100) {
                    return value;
                }
            } else {
                input.next();
            }
            System.out.println("Enter marks from 0 to 100:");
        }
    }
}
