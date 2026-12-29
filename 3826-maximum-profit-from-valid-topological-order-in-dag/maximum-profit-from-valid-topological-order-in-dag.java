class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] nd = new int[n];
        for (int[] e : edges) {
            nd[e[1]] |= (1 << e[0]);
        }

        int tm = 1 << n;
        int[] dp = new int[tm];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int i = 0; i < tm; i++) {
            if (dp[i] == -1) continue;

            int pos = Integer.bitCount(i) + 1;
            for (int j = 0; j < n; j++) {
                if ((i & (1 << j)) == 0 && (i & nd[j]) == nd[j]) {
                    int nm = i | (1 << j);
                    int np = dp[i] + score[j] * pos;
                    if (np > dp[nm]) {
                        dp[nm] = np;
                    }
                }
            }
        }

        return dp[tm - 1];
    }
}