
class Solution {

    int[][] dp;
    int[] suffixSum;

    public int stoneGameII(int[] piles) {

        int n = piles.length;

        dp = new int[n][n + 1];
        suffixSum = new int[n + 1];

        
        for (int i = n - 1; i >= 0; i--) {
            suffixSum[i] = piles[i] + suffixSum[i + 1];
        }

        return solve(0, 1, piles, n);
    }

    int solve(int i, int M, int[] piles, int n) {

        
        if (i >= n) {
            return 0;
        }

       
        if (2 * M >= n - i) {
            return suffixSum[i];
        }

        
        if (dp[i][M] != 0) {
            return dp[i][M];
        }

        int maxStones = 0;

        
        for (int X = 1; X <= 2 * M; X++) {

            int opponent = solve(
                i + X,
                Math.max(M, X),
                piles,
                n
            );

            int current = suffixSum[i] - opponent;

            maxStones = Math.max(maxStones, current);
        }

        return dp[i][M] = maxStones;
    }
}
