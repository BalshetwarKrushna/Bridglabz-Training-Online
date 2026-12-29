import java.util.Scanner;

public class Changecoin {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int paid = 2000;
        int fare = 637;

        int change = paid - fare;

        if (change < 0) {
            System.out.println("Insufficient amount");
        } else {
            System.out.println("Change Owed: Rs " + change);

            if (change >= 500) {
                System.out.println("500x" + change / 500);
                change = change % 500;
            }

            if (change >= 200) {
                System.out.println("200x" + change / 200);
                change = change % 200;
            }

            if (change >= 100) {
                System.out.println("100x" + change / 100);
                change = change % 100;
            }

            if (change >= 50) {
                System.out.println("50x" + change / 50);
                change = change % 50;
            }

            if (change >= 20) {
                System.out.println("20x" + change / 20);
                change = change % 20;
            }

            if (change >= 10) {
                System.out.println("10x" + change / 10);
                change = change % 10;
            }

            if (change >= 5) {
                System.out.println("5x" + change / 5);
                change = change % 5;
            }

            if (change >= 2) {
                System.out.println("2x" + change / 2);
                change = change % 2;
            }

            if (change >= 1) {
                System.out.println("1x" + change);
            }
        }

        input.close();
    }
}