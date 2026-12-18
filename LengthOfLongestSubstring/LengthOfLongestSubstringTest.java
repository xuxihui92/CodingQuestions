/**
 * Assertion tests for LengthOfLongestSubstring.
 * Run via: ./run.sh
 */
public class LengthOfLongestSubstringTest {
    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        LengthOfLongestSubstring sol = new LengthOfLongestSubstring();

        assertEquals(3, sol.lengthOfLongestSubstring("abcabcbb"), "abcabcbb");
        assertEquals(1, sol.lengthOfLongestSubstring("bbbbb"), "bbbbb");
        assertEquals(3, sol.lengthOfLongestSubstring("pwwkew"), "pwwkew");
        assertEquals(0, sol.lengthOfLongestSubstring(""), "empty");
        assertEquals(0, sol.lengthOfLongestSubstring(null), "null");
        assertEquals(1, sol.lengthOfLongestSubstring(" "), "single space");
        assertEquals(2, sol.lengthOfLongestSubstring("au"), "au");
        assertEquals(3, sol.lengthOfLongestSubstring("dvdf"), "dvdf");
        assertEquals(1, sol.lengthOfLongestSubstring("a"), "single char");
        assertEquals(3, sol.lengthOfLongestSubstring("abc"), "all unique");
        assertEquals(2, sol.lengthOfLongestSubstring("aab"), "aab");
        assertEquals(3, sol.lengthOfLongestSubstring("abcabcbb"), "repeat leetcode");

        System.out.println();
        System.out.println("Passed: " + passed + "  Failed: " + failed);
        if (failed > 0) {
            System.exit(1);
        }
    }

    private static void assertEquals(int expected, int actual, String name) {
        if (expected == actual) {
            passed++;
            System.out.println("PASS  " + name + "  => " + actual);
        } else {
            failed++;
            System.out.println("FAIL  " + name + "  expected=" + expected + " actual=" + actual);
        }
    }
}
