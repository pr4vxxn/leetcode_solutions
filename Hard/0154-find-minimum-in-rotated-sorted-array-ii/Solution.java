/**
 * LeetCode #154 - Find Minimum in Rotated Sorted Array II (Hard)
 * Link: https://leetcode.com/problems/find-minimum-in-rotated-sorted-array-ii/
 * Topics: Array, Binary Search
 *
 * Time Complexity: O(log n) average, O(n) worst case with all duplicates
 * Space Complexity: O(1)
 */
class Solution {
    public int findMin(int[] nums) {
        int l = 0, r = nums.length - 1;
        while (l < r) {
            int m = l + (r - l) / 2;
            if (nums[m] > nums[r]) l = m + 1;
            else if (nums[m] < nums[r]) r = m;
            else r--;
        }
        return nums[l];
    }
}
