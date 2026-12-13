class Solution {
    public int numDecodings(String s) {
        if (s == null || s.isEmpty() || s.charAt(0) == '0') return 0;

        int[] dp = new int[s.length() + 1];
        dp[0] = 1;
        dp[1] = 1;

        int prevDigit = s.charAt(0) - '0';
        for (int i = 2; i <= s.length(); i++) {
            int currDigit = s.charAt(i - 1) - '0';

            if (prevDigit < 1 || prevDigit > 2) {
                prevDigit = -1;
            }

            if (prevDigit == 2 && currDigit > 6) {
                prevDigit = -1;
            }

            if (currDigit != 0) {
                dp[i] = dp[i - 1];
            }

            if (prevDigit != -1) {
                dp[i] += dp[i - 2];
            }

            prevDigit = currDigit;
        }

        return dp[s.length()];
    }
}
