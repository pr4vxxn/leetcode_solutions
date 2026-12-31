import java.util.HashSet;
import java.util.Set;

/**
 * LeetCode #3 - Longest Substring Without Repeating Characters (Medium)
 * Link: https://leetcode.com/problems/longest-substring-without-repeating-characters/
 * Topics: Hash Table, String, Sliding Window
 *
 * Time Complexity: O(n)
 * Space Complexity: O(min(n, alphabet))
 */
class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length(), maxLength = 0, left = 0;
        Set<Character> charSet = new HashSet<>();
        for (int right = 0; right < n; right++) {
            while (charSet.contains(s.charAt(right))) {
                charSet.remove(s.charAt(left++));
            }
            charSet.add(s.charAt(right));
            maxLength = Math.max(maxLength, right - left + 1);
        }
        return maxLength;
    }
}
