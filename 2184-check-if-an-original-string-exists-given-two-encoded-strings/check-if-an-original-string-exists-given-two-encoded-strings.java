class Solution {
    public boolean possiblyEquals(String s1, String s2) {
        int m = s1.length(), n = s2.length();
        Boolean[][][] memo = new Boolean[m + 1][n + 1][2001];
        return dfs(s1, s2, 0, 0, 0, memo);
    }
    private boolean dfs(String s1, String s2, int i, int j, int diff, Boolean[][][] memo) {
        if (i == s1.length() && j == s2.length()) return diff == 0;
        if (Math.abs(diff) > 1000) return false;
        if (memo[i][j][diff + 1000] != null) return memo[i][j][diff + 1000];
        boolean ok = false;
        if (i < s1.length() && Character.isDigit(s1.charAt(i))) {
            int val = 0;
            for (int k = i; k < s1.length() && k < i + 3 && Character.isDigit(s1.charAt(k)); k++) {
                val = val * 10 + (s1.charAt(k) - '0');
                if (dfs(s1, s2, k + 1, j, diff - val, memo)) {
                    ok = true;
                    break;
                }
            }
        } else if (j < s2.length() && Character.isDigit(s2.charAt(j))) {
            int val = 0;
            for (int k = j; k < s2.length() && k < j + 3 && Character.isDigit(s2.charAt(k)); k++) {
                val = val * 10 + (s2.charAt(k) - '0');
                if (dfs(s1, s2, i, k + 1, diff + val, memo)) {
                    ok = true;
                    break;
                }
            }
        } else if (diff == 0) {
            if (i < s1.length() && j < s2.length() && s1.charAt(i) == s2.charAt(j)) {
                ok = dfs(s1, s2, i + 1, j + 1, 0, memo);
            }
        } else if (diff > 0) {
            if (i < s1.length()) ok = dfs(s1, s2, i + 1, j, diff - 1, memo);
        } else {
            if (j < s2.length()) ok = dfs(s1, s2, i, j + 1, diff + 1, memo);
        }

        return memo[i][j][diff + 1000] = ok;
    }
}