class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        if (n > m) {
            return false;
        }
        if (isSubsequence(s, t)) {
            return true;
        }
        int[] pref = new int[n];
        pref[0] = -1;
        int p = 0;
        for (int i = 1; i < n; i++) {
            while (p < m && t.charAt(p) != s.charAt(i - 1)) {
                p++;
            }
            if (p == m) {
                pref[i] = m;
            } else {
                pref[i] = p;
                p++;
            }
        }
        int[] suf = new int[n];
        suf[n - 1] = m;
        int q = m - 1;
        for (int i = n - 2; i >= 0; i--) {
            while (q >= 0 && t.charAt(q) != s.charAt(i + 1)) {
                q--;
            }
            if (q < 0) {
                suf[i] = -1;
            } else {
                suf[i] = q;
                q--;
            }
        }
        for (int i = 0; i < n; i++) {
            int left = pref[i];
            int right = suf[i];
            if (left < m && right >= 0 && right - left >= 2) {
                return true;
            }
        }
        return false;
    }
    private boolean isSubsequence(String s, String t) {
        int i = 0;
        int j = 0;
        while (i < s.length() && j < t.length()) {
            if (s.charAt(i) == t.charAt(j)) {
                i++;
            }
            j++;
        }
        return i == s.length();
    }
}