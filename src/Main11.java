public class Main11 {
    public static void main(String[] args) {

        int loaves = Integer.parseInt(args[0]);
        int buns = Integer.parseInt(args[1]);

        double loafPrice = 40.00;
        double bunPrice = 15.00;
        double bagFee = 5.00;

        double loafTotal = loaves * loafPrice;
        double bunTotal = buns * bunPrice;

        double total = loafTotal + bunTotal + bagFee;

        System.out.printf("Bread Loaves (%d x Rs %.2f): Rs %.2f%n",
                loaves, loafPrice, loafTotal);

        System.out.printf("Butter Buns (%d x Rs %.2f): Rs %.2f%n",
                buns, bunPrice, bunTotal);

        System.out.printf("Carry Bag Fee: Rs %.2f%n", bagFee);

        System.out.printf("Total Payable: Rs %.2f%n", total);
    }
}