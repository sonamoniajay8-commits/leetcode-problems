class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long total = 0;
        for (int x : nums) total += x;
        long left = 0;
        long min = Long.MAX_VALUE;
        int ans = 0;
        for (int i = 0; i < n; i++) {
            left += nums[i];
            long lAvg = left / (i + 1);
            int rCount = n - i - 1;
            long rAvg = (rCount == 0) ? 0 : (total - left) / rCount;
            long diff = Math.abs(lAvg - rAvg);
            if (diff < min) {
                min = diff;
                ans = i;
                if (min == 0) break;
            }
        }
        return ans;
    }
}