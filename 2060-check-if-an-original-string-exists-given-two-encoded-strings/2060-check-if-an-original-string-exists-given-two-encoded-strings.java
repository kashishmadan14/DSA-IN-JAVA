class Solution {
    // Memoization table: memo[i][j][diff + 1000]
    // diff ranges from -999 to +999 because at most 3 consecutive digits exist (max 999)
    private Boolean[][][] memo;

    public boolean possiblyEquals(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();
        memo = new Boolean[n + 1][m + 1][2001];
        return dfs(0, 0, 0, s1, s2);
    }

    private boolean dfs(int i, int j, int diff, String s1, String s2) {
        // Base case: both strings reached the end
        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        // Check memoized result (offset diff by 1000 to avoid negative indices)
        if (memo[i][j][diff + 1000] != null) {
            return memo[i][j][diff + 1000];
        }

        boolean res = false;

        // 1. If s1[i] is a digit, parse all possible contiguous numbers (1 to 3 digits)
        if (i < s1.length() && Character.isDigit(s1.charAt(i))) {
            int val = 0;
            for (int k = i; k < s1.length() && Character.isDigit(s1.charAt(k)); k++) {
                val = val * 10 + (s1.charAt(k) - '0');
                // Add val to diff (s1 gets ahead in wildcard length)
                if (dfs(k + 1, j, diff + val, s1, s2)) {
                    res = true;
                    break;
                }
            }
        }
        // 2. If s2[j] is a digit, parse all possible contiguous numbers (1 to 3 digits)
        else if (j < s2.length() && Character.isDigit(s2.charAt(j))) {
            int val = 0;
            for (int k = j; k < s2.length() && Character.isDigit(s2.charAt(k)); k++) {
                val = val * 10 + (s2.charAt(k) - '0');
                // Subtract val from diff (s2 catches up or gets ahead in wildcard length)
                if (dfs(i, k + 1, diff - val, s1, s2)) {
                    res = true;
                    break;
                }
            }
        }
        // 3. Neither is a digit; handle remaining wildcard balance (diff) or match characters
        else {
            if (diff > 0) {
                // s1 has extra wildcard characters; consume one character from s2 to balance
                if (j < s2.length()) {
                    res = dfs(i, j + 1, diff - 1, s1, s2);
                }
            } else if (diff < 0) {
                // s2 has extra wildcard characters; consume one character from s1 to balance
                if (i < s1.length()) {
                    res = dfs(i + 1, j, diff + 1, s1, s2);
                }
            } else {
                // diff == 0: both pointers must point to identical lowercase letters
                if (i < s1.length() && j < s2.length() && s1.charAt(i) == s2.charAt(j)) {
                    res = dfs(i + 1, j + 1, 0, s1, s2);
                }
            }
        }

        return memo[i][j][diff + 1000] = res;
    }
}
