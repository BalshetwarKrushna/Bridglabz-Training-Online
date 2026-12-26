import java.util.Arrays;
import java.util.Scanner;

public class FlattenMatrix {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Check the dimensions and the size of the resulting array.
        System.out.println("Enter rows and columns:");
        if (!input.hasNextInt()) {
            System.err.println("Invalid or missing input. Enter a whole number.");
            input.close();
            return;
        }
        int rows = input.nextInt();
        if (!input.hasNextInt()) {
            System.err.println("Invalid or missing input. Enter a whole number.");
            input.close();
            return;
        }
        int columns = input.nextInt();
        if (rows <= 0 || columns <= 0) {
            System.err.println("Rows and columns must be positive.");
            input.close();
            return;
        }
        if (rows > Integer.MAX_VALUE / columns) {
            System.err.println("The result is too large. Use smaller values.");
            input.close();
            return;
        }
        int size = rows * columns;
        int[][] matrix = new int[rows][columns];

        // Read the matrix row by row.
        System.out.println("Enter " + size + " integers:");
        for (int row = 0; row < matrix.length; row++) {
            for (int col = 0; col < matrix[row].length; col++) {
                if (!input.hasNextInt()) {
                    System.err.println("Invalid or missing input. Enter a whole number.");
                    input.close();
                    return;
                }
                matrix[row][col] = input.nextInt();
            }
        }

        // Copy each row into the next available positions.
        int[] array = new int[size];
        int index = 0;
        for (int[] row : matrix) {
            for (int value : row) {
                array[index++] = value;
            }
        }
        System.out.println("1D array: " + Arrays.toString(array));
        input.close();
    }
}
