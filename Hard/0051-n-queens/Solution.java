import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * LeetCode #51 - N-Queens (Hard)
 * Link: https://leetcode.com/problems/n-queens/
 * Topics: Array, Backtracking
 *
 * Time Complexity: O(N!)
 * Space Complexity: O(N^2)
 */
class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> res = new ArrayList<>();
        char[][] board = new char[n][n];
        for (char[] row : board) Arrays.fill(row, '.');
        boolean[] cols = new boolean[n];
        boolean[] d1 = new boolean[2 * n];
        boolean[] d2 = new boolean[2 * n];
        dfs(0, n, board, cols, d1, d2, res);
        return res;
    }

    private void dfs(int r, int n, char[][] board, boolean[] cols, boolean[] d1, boolean[] d2, List<List<String>> res) {
        if (r == n) {
            List<String> list = new ArrayList<>(n);
            for (char[] row : board) list.add(new String(row));
            res.add(list);
            return;
        }
        for (int c = 0; c < n; c++) {
            int id1 = r - c + n, id2 = r + c;
            if (cols[c] || d1[id1] || d2[id2]) continue;
            cols[c] = d1[id1] = d2[id2] = true;
            board[r][c] = 'Q';
            dfs(r + 1, n, board, cols, d1, d2, res);
            board[r][c] = '.';
            cols[c] = d1[id1] = d2[id2] = false;
        }
    }
}
