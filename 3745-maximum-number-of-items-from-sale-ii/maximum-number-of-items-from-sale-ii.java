class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int maxFactor = 0;
        long minPrice = Long.MAX_VALUE;
        for (int[] it : items) {
            if (it[0] > maxFactor) maxFactor = it[0];
            if (it[1] < minPrice) minPrice = it[1];
        }

        long[] cnt = new long[maxFactor + 1];
        for (int[] it : items) cnt[it[0]]++;

        // suffixSum[f] = total items with factor >= f
        long[] multipleCnt = new long[maxFactor + 1];
        for (int f = 1; f <= maxFactor; f++) {
            for (int m = f * 2; m <= maxFactor; m += f) {
                multipleCnt[f] += cnt[m];
            }
        }

        // Each entry: {price, maxPairsAvailable}
        List<long[]> opps = new ArrayList<>();
        for (int[] it : items) {
            int f = it[0];
            long p = it[1];
            long freeSlots = multipleCnt[f] + (cnt[f] - 1);
            if (freeSlots > 0 && p < 2 * minPrice) {
                opps.add(new long[]{p, freeSlots});
            }
        }

        opps.sort((a, b) -> Long.compare(a[0], b[0]));

        long rem = budget;
        long total = 0;
        for (long[] op : opps) {
            long p = op[0];
            long avail = op[1];
            if (rem < p) break;
            long take = Math.min(avail, rem / p);
            total += take * 2;
            rem -= take * p;
        }

        total += rem / minPrice;
        return (int) total;
    }
}