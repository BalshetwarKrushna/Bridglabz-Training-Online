public class Main14 {
    public static void main(String[] args) {

        double celsius = Double.parseDouble(args[0]);

        double fahrenheit = (celsius * 9.0 / 5.0) + 32.0;

        String status;

        if (celsius >= 37.5) {
            status = "Fever Alert";
        }
        else {
            status = "Normal Reading";
        }

        System.out.printf("Celsius: %.2f C%n", celsius);
        System.out.printf("Fahrenheit: %.2f F%n", fahrenheit);
        System.out.println("Status: " + status);
    }
}