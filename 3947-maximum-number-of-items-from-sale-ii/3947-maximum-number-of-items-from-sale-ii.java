class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int[] freq = new int[n + 1];
        int[] count = new int[n + 1];

        for (int[] item : items)
            freq[item[0]]++;

        for (int i = 1; i <= n; i++) {
            for (int j = i; j <= n; j += i) {
                count[i] += freq[j];
            }
        }

        Arrays.sort(items, (a, b) -> Integer.compare(a[1], b[1]));

        int min = items[0][1];
        int ans = 0;

        for (int[] item : items) {
            int factor = item[0];
            int price = item[1];

            if (price >= 2L * min) break;

            int buy = Math.min(budget / price, count[factor] - 1);

            ans += 2 * buy;
            budget -= buy * price;
        }

        return ans + budget / min;
    }
}