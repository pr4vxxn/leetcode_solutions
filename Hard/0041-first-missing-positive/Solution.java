/**
 * LeetCode #41 - First Missing Positive (Hard)
 * Link: https://leetcode.com/problems/first-missing-positive/
 * Topics: Array, Hash Table
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1) auxiliary space
 */
class Solution {
    public int firstMissingPositive(int[] nums) {
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            while (nums[i] > 0 && nums[i] <= n && nums[nums[i] - 1] != nums[i]) {
                int targetIdx = nums[i] - 1;
                int tmp = nums[i];
                nums[i] = nums[targetIdx];
                nums[targetIdx] = tmp;
            }
        }
        for (int i = 0; i < n; i++) {
            if (nums[i] != i + 1) return i + 1;
        }
        return n + 1;
    }
}
