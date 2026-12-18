import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 * Assertion tests for TopKFrequentPractice.
 * Run via: ./run.sh
 */
public class TopKFrequentPracticeTest {
    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        TopKFrequentPractice sol = new TopKFrequentPractice();

        assertSameElements(new int[] {1, 2}, sol.topKFrequent(new int[] {1, 1, 1, 2, 2, 3}, 2),
            "leetcode example k=2");
        assertSameElements(new int[] {1}, sol.topKFrequent(new int[] {1}, 1),
            "single element");
        assertSameElements(new int[] {}, sol.topKFrequent(new int[] {}, 2),
            "empty nums");
        assertSameElements(new int[] {}, sol.topKFrequent(null, 2),
            "null nums");
        assertSameElements(new int[] {}, sol.topKFrequent(new int[] {1, 2, 3}, 0),
            "k=0");
        assertSameElements(new int[] {1}, sol.topKFrequent(new int[] {1, 1, 1, 2, 2, 3}, 1),
            "k=1 most frequent");
        assertSameElements(new int[] {1, 2, 3}, sol.topKFrequent(new int[] {1, 1, 1, 2, 2, 3}, 3),
            "k equals unique count");
        assertSameElements(new int[] {1, 2, 3}, sol.topKFrequent(new int[] {1, 1, 1, 2, 2, 3}, 10),
            "k larger than unique count");

        System.out.println();
        System.out.println("Passed: " + passed + "  Failed: " + failed);
        if (failed > 0) {
            System.exit(1);
        }
    }

    private static void assertSameElements(int[] expected, int[] actual, String name) {
        if (actual == null) {
            fail(name, Arrays.toString(expected), "null");
            return;
        }
        if (expected.length != actual.length) {
            fail(name, Arrays.toString(expected), Arrays.toString(actual));
            return;
        }
        Set<Integer> expectedSet = toSet(expected);
        Set<Integer> actualSet = toSet(actual);
        if (expectedSet.equals(actualSet)) {
            pass(name, Arrays.toString(actual));
        } else {
            fail(name, Arrays.toString(expected), Arrays.toString(actual));
        }
    }

    private static Set<Integer> toSet(int[] arr) {
        Set<Integer> set = new HashSet<>();
        for (int x : arr) {
            set.add(x);
        }
        return set;
    }

    private static void pass(String name, String actual) {
        passed++;
        System.out.println("PASS  " + name + "  => " + actual);
    }

    private static void fail(String name, String expected, String actual) {
        failed++;
        System.out.println("FAIL  " + name + "  expected=" + expected + " actual=" + actual);
    }
}
