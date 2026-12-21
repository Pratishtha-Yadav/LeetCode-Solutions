class Solution {
    Boolean[][][] dp = new Boolean[41][41][2001];

    public boolean possiblyEquals(String s1, String s2) {
        return solve(s1, s2, 0, 0, 0);
    }

    boolean solve(String s1, String s2, int i, int j, int d) {
        if (i == s1.length() && j == s2.length())
            return d == 0;

        if (dp[i][j][d + 1000] != null)
            return dp[i][j][d + 1000];

        boolean ans = false;

        if (i < s1.length() && Character.isDigit(s1.charAt(i))) {
            int num = 0;
            for (int k = i; k < s1.length() && k < i + 3
                    && Character.isDigit(s1.charAt(k)); k++) {
                num = num * 10 + s1.charAt(k) - '0';
                ans |= solve(s1, s2, k + 1, j, d + num);
            }
        } else if (j < s2.length() && Character.isDigit(s2.charAt(j))) {
            int num = 0;
            for (int k = j; k < s2.length() && k < j + 3
                    && Character.isDigit(s2.charAt(k)); k++) {
                num = num * 10 + s2.charAt(k) - '0';
                ans |= solve(s1, s2, i, k + 1, d - num);
            }
        } else if (d > 0) {
            ans = j < s2.length() &&
                  solve(s1, s2, i, j + 1, d - 1);
        } else if (d < 0) {
            ans = i < s1.length() &&
                  solve(s1, s2, i + 1, j, d + 1);
        } else {
            ans = i < s1.length() && j < s2.length()
                    && s1.charAt(i) == s2.charAt(j)
                    && solve(s1, s2, i + 1, j + 1, 0);
        }

        return dp[i][j][d + 1000] = ans;
    }
}