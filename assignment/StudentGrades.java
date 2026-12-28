import java.util.Scanner;

public class StudentGrades {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of students: ");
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
            physics[i] = input.nextInt();
            while (physics[i] < 0 || physics[i] > 100) {
                System.out.print("Enter marks between 0 and 100: ");
                physics[i] = input.nextInt();
            }

            chemistry[i] = input.nextInt();
            while (chemistry[i] < 0 || chemistry[i] > 100) {
                System.out.print("Enter marks between 0 and 100: ");
                chemistry[i] = input.nextInt();
            }

            maths[i] = input.nextInt();
            while (maths[i] < 0 || maths[i] > 100) {
                System.out.print("Enter marks between 0 and 100: ");
                maths[i] = input.nextInt();
            }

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
}
