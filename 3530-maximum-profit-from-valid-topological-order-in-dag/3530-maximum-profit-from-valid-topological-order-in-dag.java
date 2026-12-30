class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] pre = new int[n];

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            pre[v] |= (1 << u);
        }

        int[] dp = new int[1 << n];
        Arrays.fill(dp, -1);

        dp[0] = 0;

        for (int mask = 0; mask < (1 << n); mask++) {
            if (dp[mask] == -1) continue;

            int pos = Integer.bitCount(mask) + 1;

            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) != 0) continue;

                if ((mask & pre[i]) != pre[i]) continue;

                int newMask = mask | (1 << i);

                dp[newMask] = Math.max(
                    dp[newMask],
                    dp[mask] + score[i] * pos
                );
            }
        }

        return dp[(1 << n) - 1];
    }
}