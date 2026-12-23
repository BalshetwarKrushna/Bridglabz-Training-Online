public class Main6 {
    public static void main(String[] args) {

        double income = Double.parseDouble(args[0]);
        double tax = 0;

        if (income <= 300000) {
            tax = 0;
        }
        else if (income <= 700000) {
            tax = (income - 300000) * 0.05;
        }
        else if (income <= 1200000) {
            tax = 20000 + (income - 700000) * 0.10;
        }
        else {
            tax = 70000 + (income - 1200000) * 0.15;
        }

        double cess = tax * 0.04;
        double totalTax = tax + cess;
        double netIncome = income - totalTax;

        System.out.printf("Base Tax : Rs %.2f%n", tax);
        System.out.printf("Cess (4%%) : Rs %.2f%n", cess);
        System.out.printf("Total Tax : Rs %.2f%n", totalTax);
        System.out.printf("Net Take-Home : Rs %.2f%n", netIncome);
    }
}