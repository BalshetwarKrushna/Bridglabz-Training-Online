import java.util.Scanner;

public class VotingEligibility {
    public static void main(String[] args) {
        // Read and validate numeric input, then close the scanner automatically.
        try (Scanner input = new Scanner(System.in)) {
            // Store one age for each student.
            final int studentCount = 10;
            final int votingAge = 18;
            int[] ages = new int[studentCount];
            System.out.println("Enter " + ages.length + " student ages:");
            for (int i = 0; i < ages.length; i++) {
                ages[i] = input.nextInt();
            }

            // Report invalid ages separately from students below voting age.
            for (int age : ages) {
                if (age < 0) {
                    System.out.println("Invalid age: " + age);
                } else if (age >= votingAge) {
                    System.out.println("The student with the age " + age + " can vote.");
                } else {
                    System.out.println("The student with the age " + age + " cannot vote.");
                }
            }
        } catch (java.util.NoSuchElementException error) {
            System.err.println("Invalid or missing input. Enter a whole number.");
        }
    }
}
