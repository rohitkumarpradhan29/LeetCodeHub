class Solution {
    public double minPrice(int[] prices, int[] discounts) {
        Arrays.sort(prices);

        double min = 0.0;

        if (prices.length > discounts.length) {
            Arrays.sort(discounts);
            int diff = prices.length - discounts.length;
            int j = discounts.length - 1;

          for(int i = prices.length - 1; i >= diff; i--){
            double price = ((double)prices[i] * (100 - (double)discounts[j])) / 100;
            min = min + price;
            j--;
            }
            for (int i = 0; i < diff; i++) {
                min += prices[i];
            }
        }

        if (prices.length < discounts.length) {
            Arrays.sort(discounts);
            int k = 0;
            int diff = discounts.length - prices.length;

            for (int i = diff; i < discounts.length; i++) {
                double price = (prices[k] * (100 - discounts[i])) / 100.0;
                min = min + price;
                k++;
            }
        }

        // When both arrays have the same length
        if (prices.length == discounts.length) {
            Arrays.sort(discounts);
            int j = discounts.length - 1;

            for (int i = prices.length - 1; i >= 0; i--) {
                double price = ((double) prices[i] * (100 - (double) discounts[j])) / 100;
                min = min + price;
                j--;
            }
        }

        return min;
    }
}