import java.util.Scanner;

public class MeanPlayerHeight {
    public static void main(String[] args) {
        // Read and validate numeric input, then close the scanner automatically.
        try (Scanner input = new Scanner(System.in)) {
            // Read one positive height per player in the same unit.
            final int teamSize = 11;
            double[] heights = new double[teamSize];
            System.out.println("Enter " + heights.length + " player heights in cm:");
            for (int i = 0; i < heights.length; i++) {
                heights[i] = input.nextDouble();
                if (!Double.isFinite(heights[i]) || heights[i] <= 0) {
                    System.err.println("Height must be a positive, finite number.");
                    return;
                }
            }

            // Divide the sum by the number of players.
            double total = 0.0;
            for (double height : heights) {
                total += height;
            }
            if (!Double.isFinite(total)) {
                System.err.println("Total height is too large.");
                return;
            }
            double mean = total / heights.length;
            System.out.println("Mean height: " + mean + " cm");
        } catch (java.util.NoSuchElementException error) {
            System.err.println("Invalid or missing input. Enter a decimal number.");
        }
    }
}
