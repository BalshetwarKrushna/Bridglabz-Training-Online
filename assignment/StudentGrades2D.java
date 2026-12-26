import java.util.Scanner;

public class StudentGrades2D {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = input.nextInt();
        if (n <= 0) {
            System.out.println("Count must be positive.");
            return;
        }

        // Columns: physics, chemistry, maths
        int[][] marks = new int[n][3];
        double[] percentage = new double[n];
        char[] grade = new char[n];

        for (int i = 0; i < n; i++) {
            System.out.println("Student " + (i + 1) + " - enter physics, chemistry and maths marks:");
            for (int j = 0; j < marks[i].length; j++) {
                marks[i][j] = input.nextInt();
                while (marks[i][j] < 0 || marks[i][j] > 100) {
                    System.out.print("Enter marks between 0 and 100: ");
                    marks[i][j] = input.nextInt();
                }
            }

            // Each subject is out of 100.
            int total = marks[i][0] + marks[i][1] + marks[i][2];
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
                    i + 1, marks[i][0], marks[i][1], marks[i][2], percentage[i], grade[i]);
        }
        input.close();
    }
}
