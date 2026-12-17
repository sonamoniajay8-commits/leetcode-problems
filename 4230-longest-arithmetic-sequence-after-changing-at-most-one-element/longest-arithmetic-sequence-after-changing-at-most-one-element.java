class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 2) return n;
        int[] leftSameDiff = new int[n];
        int[] rightSameDiff = new int[n];
        java.util.Arrays.fill(leftSameDiff, 1);
        java.util.Arrays.fill(rightSameDiff, 1);
        int ans = 2;
        int cur = 2;
        int prevDiff = nums[1] - nums[0];
        ans = Math.max(ans, Math.min(n, cur + 1));
        for (int i = 2; i < n; i++) {
            int d = nums[i] - nums[i - 1];
            if (d == prevDiff) {
                cur++;
            } else {
                cur = 2;
                prevDiff = d;
            }
            ans = Math.max(ans, cur);
            if (i + 1 < n) {
                ans = Math.max(ans, cur + 1);
            }
        }
        cur = 2;
        prevDiff = nums[n - 1] - nums[n - 2];
        ans = Math.max(ans, Math.min(n, cur + 1));
        for (int i = n - 3; i >= 0; i--) {
            int d = nums[i + 1] - nums[i];
            if (d == prevDiff) {
                cur++;
            } else {
                cur = 2;
                prevDiff = d;
            }
            ans = Math.max(ans, cur);
            if (i - 1 >= 0) {
                ans = Math.max(ans, cur + 1);
            }
        }
        int[] endLen = new int[n];
        endLen[0] = 1;
        endLen[1] = 2;
        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                endLen[i] = endLen[i - 1] + 1;
            } else {
                endLen[i] = 2;
            }
        }
        int[] startLen = new int[n];
        startLen[n - 1] = 1;
        startLen[n - 2] = 2;
        for (int i = n - 3; i >= 0; i--) {
            if (nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                startLen[i] = startLen[i + 1] + 1;
            } else {
                startLen[i] = 2;
            }
        }
        for (int i = 1; i < n - 1; i++) {
            long span = (long) nums[i + 1] - (long) nums[i - 1];
            if (span % 2 == 0) {
                long d = span / 2;
                int l = 1;
                if (i - 2 >= 0 && (long) nums[i - 1] - (long) nums[i - 2] == d) {
                    l = endLen[i - 1];
                }
                int r = 1;
                if (i + 2 < n && (long) nums[i + 2] - (long) nums[i + 1] == d) {
                    r = startLen[i + 1];
                }
                ans = Math.max(ans, l + 1 + r);
            }
        }
        return ans;
    }
}