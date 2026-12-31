/**
 * LeetCode #53 - Maximum Subarray (Medium)
 * Link: https://leetcode.com/problems/maximum-subarray/
 * Topics: Array, Divide and Conquer, Dynamic Programming
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */
class Solution {
    public int maxSubArray(int[] nums) {
        int cur = nums[0], best = nums[0];
        for (int i = 1; i < nums.length; i++) {
            cur = Math.max(nums[i], cur + nums[i]);
            best = Math.max(best, cur);
        }
        return best;
    }
}
