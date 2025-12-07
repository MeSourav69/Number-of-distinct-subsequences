// Number of distinct subsequences
class Solution {
    static final int MOD = 1000000007;

    int distinctSubseq(String str) {
        int n = str.length();

        // dp[i] = number of distinct subsequences till index i
        long[] dp = new long[n + 1];
        dp[0] = 1; // empty subsequence

        // last occurrence of each character
        int[] last = new int[26];
        Arrays.fill(last, -1);

        for (int i = 1; i <= n; i++) {
            char c = str.charAt(i - 1);
            dp[i] = (dp[i - 1] * 2) % MOD;

            int idx = c - 'a';

            // If character appeared before, subtract duplicates
            if (last[idx] != -1) {
                dp[i] = (dp[i] - dp[last[idx] - 1] + MOD) % MOD;
            }

            // Update last occurrence
            last[idx] = i;
        }

        return (int) dp[n];
    }
}
