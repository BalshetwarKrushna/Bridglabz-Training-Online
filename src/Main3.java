//
//3. Student Subject Marks 3x3 Group-Average Grid
//Scenario:
//Teacher Kavita keeps marks for 3 students across 3 subjects (Math, Science, English) inside a
//3-by-3 table. Before the parent meeting, she prints every student's individual average as well as
//the group average for each subject column.
//Sum across rows for student averages and down columns for subject averages.
//        1. Row Averages: Compute average marks per student.
//2. Column Averages: Compute average marks per subject.
//        Problem Requirement
//Compute both per-row student averages and per-column subject averages across a 3-by-3
//table.
//        Sample Input
//S1:[80,70,90] | S2:[60,80,70] | S3:[100,90,80]
//Sample Output
//Student 1 Avg: 80.00 | Student 2 Avg: 70.00 | Student 3 Avg: 90.00
//Subject 1 Avg: 80.00 | Subject 2 Avg: 80.00 | Subject 3 Avg: 80.00
//

public class Main3 {
    public static void main(String[] args) {

        int[][] arr = {
                {1, 2, 3},
                {6, 7, 8},
                {21, 22, 23}
        };

        int n = arr.length;
        int m = arr[0].length;

        // Student-wise average
        for (int i = 0; i < n; i++) {
            int sum = 0;

            for (int j = 0; j < m; j++) {
                sum = sum + arr[i][j];
            }

            double avg = (double) sum / m;
            System.out.printf("Student %d Avg: %.2f", i + 1, avg);

            if (i < n - 1)
                System.out.print(" | ");
        }

        System.out.println();

        // Subject-wise average
        for (int j = 0; j < m; j++) {
            int sum = 0;

            for (int i = 0; i < n; i++) {
                sum += arr[i][j];
            }

            double avg = (double) sum / n;
            System.out.printf("Subject %d Avg: %.2f", j + 1, avg);

            if (j < m - 1)
                System.out.print(" | ");
        }
    }
}
