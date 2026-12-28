public class TerrainMap {
    public static void main(String[] args) {

        int rows = Integer.parseInt(args[0]);
        int cols = Integer.parseInt(args[1]);

        int[][] matrix = new int[rows][cols];
        int k = 2;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = Integer.parseInt(args[k++]);
            }
        }

        boolean found = false;

        for (int i = 0; i < rows; i++) {

            int min = matrix[i][0];
            int minCol = 0;
            boolean unique = true;

            // Find minimum in each row
            for (int j = 1; j < cols; j++) {
                if (matrix[i][j] < min) {
                    min = matrix[i][j];
                    minCol = j;
                    unique = true;
                } else if (matrix[i][j] == min) {
                    unique = false;
                }
            }

            if (!unique) {
                continue;
            }

            // Check maximum in that column
            boolean isMax = true;

            for (int j = 0; j < rows; j++) {
                if (j != i && matrix[j][minCol] >= min) {
                    isMax = false;
                    break;
                }
            }

            if (isMax) {
                System.out.println("Saddle Point: " + min);
                System.out.println("Row: " + (i + 1));
                System.out.println("Column: " + (minCol + 1));
                found = true;
            }
        }

        if (!found) {
            System.out.println("No Saddle Point Found");
        }
    }
}