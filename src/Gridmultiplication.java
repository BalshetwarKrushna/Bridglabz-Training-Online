import java.util.Arrays;

public class Gridmultiplication {
    public static void main(String[] args) {

        int[][] a = {{1, 2}, {3, 4}};
        int[][] b = {{5, 6}, {7, 8}};

        int n = a.length;
        int[][] result = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {

                int sum = 0;

                for (int k = 0; k < n; k++) {
                    sum += a[i][k] * b[k][j];
                }

                result[i][j] = sum;
            }
        }

        System.out.println("Product Grid:");

        for (int[] row : result) {
            System.out.println(Arrays.toString(row));
        }
    }
}