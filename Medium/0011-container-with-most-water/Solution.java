/**
 * LeetCode #11 - Container With Most Water (Medium)
 * Link: https://leetcode.com/problems/container-with-most-water/
 * Topics: Array, Two Pointers, Greedy
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */
class Solution {
    public int maxArea(int[] height) {
        int maxArea = 0, l = 0, r = height.length - 1;
        while (l < r) {
            int h = Math.min(height[l], height[r]);
            maxArea = Math.max(maxArea, (r - l) * h);
            if (height[l] < height[r]) l++;
            else r--;
        }
        return maxArea;
    }
}
