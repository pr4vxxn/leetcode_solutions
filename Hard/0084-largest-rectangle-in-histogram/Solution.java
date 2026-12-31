/**
 * LeetCode #84 - Largest Rectangle in Histogram (Hard)
 * Link: https://leetcode.com/problems/largest-rectangle-in-histogram/
 * Topics: Array, Stack, Monotonic Stack
 *
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */
class Solution {
    public int largestRectangleArea(int[] heights) {
        int n = heights.length, maxArea = 0;
        int[] st = new int[n + 1];
        int top = -1;
        for (int i = 0; i <= n; i++) {
            int h = (i == n) ? 0 : heights[i];
            while (top >= 0 && heights[st[top]] > h) {
                int height = heights[st[top--]];
                int width = (top < 0) ? i : (i - st[top] - 1);
                maxArea = Math.max(maxArea, height * width);
            }
            st[++top] = i;
        }
        return maxArea;
    }
}
