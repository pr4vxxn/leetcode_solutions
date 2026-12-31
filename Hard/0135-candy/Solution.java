import java.util.Arrays;

/**
 * LeetCode #135 - Candy (Hard)
 * Link: https://leetcode.com/problems/candy/
 * Topics: Array, Greedy
 *
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */
class Solution {
    public int candy(int[] ratings) {
        int n = ratings.length;
        int[] c = new int[n];
        Arrays.fill(c, 1);
        for (int i = 1; i < n; i++) {
            if (ratings[i] > ratings[i - 1]) c[i] = c[i - 1] + 1;
        }
        int sum = c[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            if (ratings[i] > ratings[i + 1]) c[i] = Math.max(c[i], c[i + 1] + 1);
            sum += c[i];
        }
        return sum;
    }
}
