class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int ans = 0;
        int prev = -2;
        for (int i = 0; i < n; i++) {
            if (hamsters.charAt(i) == 'H') {
                if (prev == i - 1) {
                    continue;
                }
                if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                    ans++;
                    prev = i + 1;
                } else if (i > 0 && hamsters.charAt(i - 1) == '.') {
                    ans++;
                    prev = i - 1;
                } else {
                    return -1;
                }
            }
        }
        return ans;
    }
}