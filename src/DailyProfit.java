public class DailyProfit {
    public static void main(String[] args) {

        int n = Integer.parseInt(args[0]);
        int[] profit = new int[n];

        for (int i = 0; i < n; i++) {
            profit[i] = Integer.parseInt(args[i + 1]);
        }

        int currentSum = profit[0];
        int maxSum = profit[0];

        for (int i = 1; i < n; i++) {
            currentSum = Math.max(profit[i], currentSum + profit[i]);
            maxSum = Math.max(maxSum, currentSum);
        }

        System.out.println("Best Unbroken Streak Total: " + maxSum);
    }
}
// -2,1,-3,4,-1,2,1,-5