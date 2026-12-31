/**
 * LeetCode #42 - Trapping Rain Water (Hard)
 * Link: https://leetcode.com/problems/trapping-rain-water/
 * Topics: Array, Two Pointers, Dynamic Programming, Monotonic Stack
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */
class Solution {
    public int trap(int[] height) {
        int l = 0, r = height.length - 1;
        int leftMax = 0, rightMax = 0, ans = 0;
        while (l < r) {
            if (height[l] < height[r]) {
                if (height[l] >= leftMax) leftMax = height[l];
                else ans += leftMax - height[l];
                l++;
            } else {
                if (height[r] >= rightMax) rightMax = height[r];
                else ans += rightMax - height[r];
                r--;
            }
        }
        return ans;
    }
}
