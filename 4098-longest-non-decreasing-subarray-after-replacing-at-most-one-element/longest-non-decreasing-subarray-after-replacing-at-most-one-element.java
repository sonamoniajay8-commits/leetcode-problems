class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        int[] p = new int[n];
        int[] s = new int[n];
        p[0] = 1;
        int ans = 1;
        for (int i = 1; i < n; i++) {
            p[i] = nums[i] >= nums[i - 1] ? p[i - 1] + 1 : 1;
            ans = Math.max(ans, p[i]);
        }
        s[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            s[i] = nums[i] <= nums[i + 1] ? s[i + 1] + 1 : 1;
        }
        for (int i = 0; i < n; i++) {
            int l = i > 0 ? p[i - 1] : 0;
            int r = i + 1 < n ? s[i + 1] : 0;
            ans = Math.max(ans, Math.max(l + 1, r + 1));
            if (i > 0 && i + 1 < n && nums[i - 1] <= nums[i + 1]) {
                ans = Math.max(ans, l + 1 + r);
            }
        }
        return ans;
    }
}