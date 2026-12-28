import java.util.ArrayList;

public class PrimeFactor {
    public static void main(String[] args) {

        int number = Integer.parseInt(args[0]);
        int n = number;

        ArrayList<Integer> factors = new ArrayList<>();

        for (int d = 2; d <= n / d; d++) {

            while (n % d == 0) {
                factors.add(d);
                n = n / d;
            }
        }

        if (n > 1) {
            factors.add(n);
        }

        System.out.println("Prime Factors of " + number + ": " + factors);
    }
}