/**
 * LeetCode #52 - N-Queens II (Hard)
 * Link: https://leetcode.com/problems/n-queens-ii/
 * Topics: Backtracking
 *
 * Time Complexity: O(N!)
 * Space Complexity: O(N)
 */
class Solution {
    public int totalNQueens(int n) {
        return dfs(0, n, new boolean[n], new boolean[2 * n], new boolean[2 * n]);
    }

    private int dfs(int r, int n, boolean[] cols, boolean[] d1, boolean[] d2) {
        if (r == n) return 1;
        int count = 0;
        for (int c = 0; c < n; c++) {
            int id1 = r - c + n, id2 = r + c;
            if (cols[c] || d1[id1] || d2[id2]) continue;
            cols[c] = d1[id1] = d2[id2] = true;
            count += dfs(r + 1, n, cols, d1, d2);
            cols[c] = d1[id1] = d2[id2] = false;
        }
        return count;
    }
}
