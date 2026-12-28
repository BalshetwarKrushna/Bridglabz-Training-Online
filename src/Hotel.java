public class Hotel {
    public static void main(String[] args) {

        String Room = args[0];
        int night = Integer.parseInt(args[1]);
        String Peak_season = args[2];
        String Weekend = args[3];
        String Breakfast = args[4];

        double base = 0;

        switch (Room) {
            case "D":
                base = 4000;
                break;

            case "S":
                base = 2500;
                break;

            case "U":
                base = 7000;
                break;

            default:
                System.out.println("Invalid Room");
                return;
        }

        if (night <= 0) {
            System.out.println("Invalid number of nights");
            return;
        }

        if (Peak_season.equalsIgnoreCase("yes")) {
            double extra = base * 0.25;
            base = base + extra;
        }

        if (Weekend.equalsIgnoreCase("yes")) {
            base = base + 500;
        }

        if (Breakfast.equalsIgnoreCase("yes")) {
            base = base + 350;
        }

        double total = base * night;

        System.out.printf("Nightly Rate : Rs %.2f%n", base);
        System.out.printf("%d-Night Total: Rs %.2f%n", night, total);
    }
}