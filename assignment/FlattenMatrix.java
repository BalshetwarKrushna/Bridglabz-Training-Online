import java.util.Arrays;
import java.util.Scanner;

public class FlattenMatrix {
    public static void main(String[] args) {
        // Read and validate numeric input, then close the scanner automatically.
        try (Scanner input = new Scanner(System.in)) {
            // Check the dimensions and the size of the resulting array.
            System.out.println("Enter rows and columns:");
            int rows = input.nextInt();
            int columns = input.nextInt();
            if (rows <= 0 || columns <= 0) {
                System.err.println("Rows and columns must be positive.");
                return;
            }
            int size = Math.multiplyExact(rows, columns);
            int[][] matrix = new int[rows][columns];

            // Read the matrix row by row.
            System.out.println("Enter " + size + " integers:");
            for (int row = 0; row < matrix.length; row++) {
                for (int col = 0; col < matrix[row].length; col++) {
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
        } catch (java.util.NoSuchElementException error) {
            System.err.println("Invalid or missing input. Enter a whole number.");
        } catch (ArithmeticException error) {
            System.err.println("The result is too large. Use smaller values.");
        }
    }
}
