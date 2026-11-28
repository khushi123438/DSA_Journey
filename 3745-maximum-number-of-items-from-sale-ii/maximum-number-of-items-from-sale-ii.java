class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int max = 0;
        int minPrice = Integer.MAX_VALUE;

        int[] freq = new int[n + 1];

        for (int[] item : items) {
            max = Math.max(max, item[0]);
            minPrice = Math.min(minPrice, item[1]);
            freq[item[0]]++;
        }

        for (int i = 1; i <= max; i++) {
            for (int j = i * 2; j <= max; j += i) {
                freq[i] += freq[j];
            }
        }

        Arrays.sort(items, (a, b) -> Integer.compare(a[1], b[1]));

        long remaining = budget;
        long ans = 0;

        for (int[] item : items) {
            int factor = item[0];
            int price = item[1];

            if (price >= 2L * minPrice) {
                break;
            }

            int gain = freq[factor] - 1;

            if (gain <= 0) {
                continue;
            }

            long take = Math.min((long) gain, remaining / price);

            ans += take * 2;
            remaining -= take * price;
        }

        ans += remaining / minPrice;

        return (int) ans;
    }
}