public class Stockprice {
    public static void main(String[] args) {

        int[] prices = {70, 15, 50, 30, 65, 40};

        int minPrice = prices[0];
        int maxProfit = 0;
        int buyPrice = 0;
        int sellPrice = 0;

        for (int i = 1; i < prices.length; i++) {

            int profit = prices[i] - minPrice;

            if (profit > maxProfit) {
                maxProfit = profit;
                buyPrice = minPrice;
                sellPrice = prices[i];
            }

            if (prices[i] < minPrice) {
                minPrice = prices[i];
            }
        }

        if (maxProfit > 0) {
            System.out.println("Best Trade Profit: Rs " + maxProfit
                    + " (Buy @ Rs " + buyPrice
                    + ", Sell @ Rs " + sellPrice + ")");
        } else {
            System.out.println("Best Trade Profit: Rs 0");
        }
    }
}