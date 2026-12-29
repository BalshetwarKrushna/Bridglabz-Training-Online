import java.util.Scanner;

public class ParcelRating {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String fragile = "YES";
        String perishable = "No";
        String express = "YES";
        int distance = 250;

        int score = 0;
        String tier;

        if (fragile.equalsIgnoreCase("Yes")) {
            score += 40;
        }

        if (perishable.equalsIgnoreCase("Yes")) {
            score += 50;
        }

        if (express.equalsIgnoreCase("Yes")) {
            score += 30;
        }

        if (distance > 200) {
            score += 20;
        }

        if (score >= 80) {
            tier = "Tier-1 Urgent";
        } else if (score >= 40) {
            tier = "Tier-2 Fast";
        } else {
            tier = "Tier-3 Standard";
        }

        System.out.println("Priority Score: " + score + " | Tier: " + tier);

        input.close();
    }
}