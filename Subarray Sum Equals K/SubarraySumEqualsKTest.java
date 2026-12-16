/**
 * Assertion tests for SubarraySumEqualsK.
 * Run via: ./run.sh
 */
public class SubarraySumEqualsKTest {
    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        SubarraySumEqualsK solver = new SubarraySumEqualsK();

        assertEquals(2, solver.subarraySum(new int[] {1, 1, 1}, 2),
            "leetcode: [1,1,1], k=2");
        assertEquals(2, solver.subarraySum(new int[] {1, 2, 3}, 3),
            "leetcode: [1,2,3], k=3");
        assertEquals(0, solver.subarraySum(new int[] {}, 3),
            "empty array");
        assertEquals(0, solver.subarraySum(null, 3),
            "null array");
        assertEquals(3, solver.subarraySum(new int[] {1, -1, 1}, 1),
            "with negatives: [1,-1,1], k=1");

        assertEquals(0, solver.subarraySum(new int[] {1, 2, 3}, 7),
            "no subarray equals k");
        assertEquals(1, solver.subarraySum(new int[] {1}, 1),
            "single element equals k");
        assertEquals(0, solver.subarraySum(new int[] {1}, 0),
            "single element, k=0");
        assertEquals(6, solver.subarraySum(new int[] {0, 0, 0}, 0),
            "zeros with k=0");
        assertEquals(3, solver.subarraySum(new int[] {1, 2, 1, 2}, 3),
            "overlapping windows");
        assertEquals(1, solver.subarraySum(new int[] {-1, -1, 1}, 0),
            "negatives sum to 0");
        assertEquals(3, solver.subarraySum(new int[] {1, 1, 1, 1}, 2),
            "[1,1,1,1] k=2 has 3 subarrays");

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
