public class Seatingchart {
    public static void main(String[] args) {

        int[][] grid = {
                {8, 1, 6},
                {3, 5, 7},
                {4, 9, 2}
        };

        int n = grid.length;
        int target = 0;


        for (int i = 0; i < n; i++) {
            target += grid[0][i];
        }


        for (int i = 0; i < n; i++) {

            int rowSum = 0;
            int colSum = 0;

            for (int j = 0; j < n; j++) {
                rowSum += grid[i][j];
                colSum += grid[j][i];
            }

            if (rowSum != target || colSum != target) {
                System.out.println("Not Magic");
                return;
            }
        }


        int d1 = 0;
        int d2 = 0;

        for (int i = 0; i < n; i++) {
            d1 += grid[i][i];
            d2 += grid[i][n - 1 - i];
        }

        if (d1 != target || d2 != target) {
            System.out.println("Not Magic");
            return;
        }

        System.out.println("Magic Square Check: Valid"
                + " (Target Sum: " + target + ")");
    }
}