import java.util.HashSet;
import java.util.Set;

/**
 * LeetCode #128 - Longest Consecutive Sequence (Medium)
 * Link: https://leetcode.com/problems/longest-consecutive-sequence/
 * Topics: Array, Hash Table, Union-Find
 *
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */
class Solution {
    public int longestConsecutive(int[] nums) {
        if (nums == null || nums.length == 0) return 0;
        Set<Integer> set = new HashSet<>(nums.length * 2);
        for (int x : nums) set.add(x);
        int best = 0;
        for (int x : set) {
            if (!set.contains(x - 1)) {
                int y = x + 1;
                while (set.contains(y)) y++;
                best = Math.max(best, y - x);
            }
        }
        return best;
    }
}
