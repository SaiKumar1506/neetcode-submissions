
class Solution {
    public String longestPalindrome(String s) {
        String t = new StringBuilder(s).reverse().toString();

        int n = s.length();
        int[][] dp = new int[n + 1][n + 1];

        int maxLen = 0;
        int endIndex = 0;

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {

                if (s.charAt(i - 1) == t.charAt(j - 1)) {
                    dp[i][j] = 1 + dp[i - 1][j - 1];

                    int len = dp[i][j];

                    int originalStart = n - j;
                    int currentStart = i - len;

                    if (originalStart == currentStart && len > maxLen) {
                        maxLen = len;
                        endIndex = i;
                    }

                } else {
                    dp[i][j] = 0;
                }
            }
        }

        return s.substring(endIndex - maxLen, endIndex);
    }
}
