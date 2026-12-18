import java.util.HashSet;
import java.util.Set;

/**
 * 【题目】无重复字符的最长子串（Longest Substring Without Repeating Characters，LeetCode 3）
 * 【要解决】给定字符串 s，求其中不含重复字符的最长连续子串的长度。
 * 【思路关键词】滑动窗口 + HashSet；右指针扩展，遇重复则从左边 remove 并移动 left，直到窗口合法。
 */
public class LengthOfLongestSubstring {
    public int lengthOfLongestSubstring(String s) {
        if (s == null || s.isEmpty()) {
            return 0;
        }

        Set<Character> set = new HashSet<>();
        int left = 0;
        int maxLen = 0;

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            while (set.contains(c)) {
                set.remove(s.charAt(left));
                left++;
            }
            set.add(c);
            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }

    public static void main(String[] args) {
        LengthOfLongestSubstring sol = new LengthOfLongestSubstring();
        System.out.println(sol.lengthOfLongestSubstring("abcabcbb")); // 期望 3  ("abc")
        System.out.println(sol.lengthOfLongestSubstring("bbbbb"));    // 期望 1  ("b")
        System.out.println(sol.lengthOfLongestSubstring("pwwkew"));   // 期望 3  ("wke")
        System.out.println(sol.lengthOfLongestSubstring(""));         // 期望 0
    }
}
