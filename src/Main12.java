public class Main12 {
    public static void main(String[] args) {

        double distance = Double.parseDouble(args[0]);
        double mileage = Double.parseDouble(args[1]);
        double petrolPrice = Double.parseDouble(args[2]);
        int friends = Integer.parseInt(args[3]);

        double fuel = distance / mileage;

        double totalCost = fuel * petrolPrice;

        double share = totalCost / friends;

        System.out.printf("Fuel Needed: %.2f L%n", fuel);

        System.out.printf("Total Fuel Cost: Rs %.2f%n", totalCost);

        System.out.printf("Share Per Head: Rs %.2f%n", share);
    }
}