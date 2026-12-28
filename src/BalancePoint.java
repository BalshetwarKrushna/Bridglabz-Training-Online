public class BalancePoint {
    public static void main(String[] args) {

        int[] weights = {1, 7, 3, 6, 5, 6};

        int n = weights.length;
        int[] prefix = new int[n];

        prefix[0] = weights[0];


        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] + weights[i];
        }
       //[1, 8, 11, 17, 22, 28]
        int total = prefix[n - 1];


        for (int i = 0; i < n; i++) {

            int left = prefix[i] - weights[i];
            int right = total - prefix[i];

            if (left == right) {
                System.out.println("Balance Point: Slot "
                        + (i + 1) + " (Weight: "
                        + weights[i] + ")");
                return;
            }
        }

        System.out.println("No Balance Point");
    }
}