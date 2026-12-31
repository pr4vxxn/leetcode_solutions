import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * LeetCode #56 - Merge Intervals (Medium)
 * Link: https://leetcode.com/problems/merge-intervals/
 * Topics: Array, Sorting
 *
 * Time Complexity: O(n log n)
 * Space Complexity: O(n)
 */
class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        List<int[]> merged = new ArrayList<>();
        for (int[] cur : intervals) {
            if (merged.isEmpty() || merged.get(merged.size() - 1)[1] < cur[0]) {
                merged.add(cur);
            } else {
                merged.get(merged.size() - 1)[1] = Math.max(merged.get(merged.size() - 1)[1], cur[1]);
            }
        }
        return merged.toArray(new int[merged.size()][]);
    }
}
