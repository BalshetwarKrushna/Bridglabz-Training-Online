import java.util.Scanner;

public class MeanPlayerHeight {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read one positive height per player in the same unit.
        final int teamSize = 11;
        double[] heights = new double[teamSize];
        System.out.println("Enter " + heights.length + " player heights in cm:");
        for (int i = 0; i < heights.length; i++) {
            if (!input.hasNextDouble()) {
                System.err.println("Invalid or missing input. Enter a decimal number.");
                input.close();
                return;
            }
            heights[i] = input.nextDouble();
            if (!Double.isFinite(heights[i]) || heights[i] <= 0) {
                System.err.println("Height must be a positive, finite number.");
                input.close();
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
            input.close();
            return;
        }
        double mean = total / heights.length;
        System.out.println("Mean height: " + mean + " cm");
        input.close();
    }
}
