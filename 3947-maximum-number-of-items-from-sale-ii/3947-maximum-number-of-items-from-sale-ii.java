import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int[] freq = new int[n + 1];
        int minPrice = Integer.MAX_VALUE;

        for (int[] item : items) {
            freq[item[0]]++;
            minPrice = Math.min(minPrice, item[1]);
        }

        int[] multiples = new int[n + 1];

        for (int f = 1; f <= n; f++) {
            for (int m = f; m <= n; m += f) {
                multiples[f] += freq[m];
            }
        }

        List<int[]> candidates = new ArrayList<>();

        for (int[] item : items) {
            int factor = item[0];
            int price = item[1];
            int gain = multiples[factor] - 1;

            if (gain > 0 && price < 2L * minPrice) {
                candidates.add(new int[]{price, gain});
            }
        }

        candidates.sort((a, b) -> Integer.compare(a[0], b[0]));

        long remainingBudget = budget;
        long answer = 0;

        for (int[] candidate : candidates) {
            int price = candidate[0];
            int gain = candidate[1];

            long buy = Math.min((long) gain, remainingBudget / price);

            answer += buy * 2;
            remainingBudget -= buy * price;
        }

        answer += remainingBudget / minPrice;

        return (int) answer;
    }
}