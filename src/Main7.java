public class Main7 {
    public static void main(String[] args) {

        char zone = args[0].charAt(0);
        double weight = Double.parseDouble(args[1]);
        String hazardous = args[2];
        String priority = args[3];

        int rate = 0;
        double heavyFee = 0;
        double hazardFee = 0;

        if (zone == 'N') {
            rate = 12;
        }
        else if (zone == 'S') {
            rate = 15;
        }
        else if (zone == 'E') {
            rate = 18;
        }
        else if (zone == 'W') {
            rate = 14;
        }

        double base = weight * rate;

        if (weight > 50) {
            heavyFee = base * 0.10;
        }

        if (hazardous.equalsIgnoreCase("Yes")) {
            hazardFee = 500;
        }

        double total = base + heavyFee + hazardFee;

        if (priority.equalsIgnoreCase("Yes")) {
            total = total * 1.25;
        }

        System.out.printf("Base Charge: %.2f%n", base);
        System.out.printf("Heavy Fee: %.2f%n", heavyFee);
        System.out.printf("Hazard Fee: %.2f%n", hazardFee);
        System.out.printf("Priority Total: %.2f%n", total);
    }
}