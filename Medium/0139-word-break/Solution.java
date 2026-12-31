import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * LeetCode #139 - Word Break (Medium)
 * Link: https://leetcode.com/problems/word-break/
 * Topics: Array, Hash Table, String, Dynamic Programming, Trie
 *
 * Time Complexity: O(n^2)
 * Space Complexity: O(n + D)
 */
class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        Set<String> set = new HashSet<>(wordDict);
        int n = s.length();
        boolean[] dp = new boolean[n + 1];
        dp[0] = true;
        for (int i = 1; i <= n; i++) {
            for (int j = 0; j < i; j++) {
                if (dp[j] && set.contains(s.substring(j, i))) {
                    dp[i] = true;
                    break;
                }
            }
        }
        return dp[n];
    }
}
