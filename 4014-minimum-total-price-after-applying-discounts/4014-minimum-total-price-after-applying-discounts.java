class Solution {
    public double minPrice(int[] prices, int[] discounts) {
        Arrays.sort(prices);
        Arrays.sort(discounts);

        double total = 0;
        int diff = Math.abs(prices.length - discounts.length);

        if (prices.length > discounts.length) {

            for (int i = diff; i < prices.length; i++) {
                total += prices[i] * (double) (100 - discounts[i - diff]) / 100;
            }

            for (int i = 0; i < diff; i++) {
                total += prices[i];
            }

        } else if (prices.length < discounts.length) {

            for (int i = 0; i < prices.length; i++) {
                total += prices[i] * (double) (100 - discounts[diff + i]) / 100;
            }

        } else {

            for (int i = 0; i < prices.length; i++) {
                total += prices[i] * (double) (100 - discounts[i]) / 100;
            }
        }

        return total;
    }
}