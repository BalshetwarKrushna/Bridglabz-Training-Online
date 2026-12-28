public class SmartAc {
    public static void main(String[] args) {

        String season = args[0];
        int temp = Integer.parseInt(args[1]);

        switch (season) {

            case "S":
                if (temp > 28) {
                    System.out.println("HIGH COOL");
                }
                else if (temp < 23) {
                    System.out.println("FAN ONLY");
                }
                else {
                    System.out.println("ECO COOL");
                }
                break;

            case "W":
                if (temp > 22) {
                    System.out.println("FAN ONLY");
                }
                else if (temp < 16) {
                    System.out.println("HIGH HEAT");
                }
                else {
                    System.out.println("ECO HEAT");
                }
                break;

            default:
                System.out.println("Invalid");
                return;
        }
    }
}