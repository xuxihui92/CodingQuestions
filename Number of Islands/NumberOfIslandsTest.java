/**
 * Assertion tests for NumberOfIslands.
 * Run via: ./run.sh
 */
public class NumberOfIslandsTest {
    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        NumberOfIslands solver = new NumberOfIslands();

        assertEquals(3, solver.numIslands(copy(new char[][] {
            {'1', '1', '0', '0', '0'},
            {'1', '1', '0', '0', '0'},
            {'0', '0', '1', '0', '0'},
            {'0', '0', '0', '1', '1'}
        })), "leetcode example: 3 islands");

        assertEquals(1, solver.numIslands(copy(new char[][] {
            {'1', '1', '1', '1', '0'},
            {'1', '1', '0', '1', '0'},
            {'1', '1', '0', '0', '0'},
            {'0', '0', '0', '0', '0'}
        })), "leetcode example: 1 island");

        assertEquals(0, solver.numIslands(copy(new char[][] {
            {'0', '0'},
            {'0', '0'}
        })), "all water");

        assertEquals(1, solver.numIslands(copy(new char[][] {
            {'1'}
        })), "single land cell");

        assertEquals(0, solver.numIslands(copy(new char[][] {
            {'0'}
        })), "single water cell");

        assertEquals(1, solver.numIslands(copy(new char[][] {
            {'1', '1', '1'},
            {'0', '1', '0'},
            {'1', '1', '1'}
        })), "connected C-shape is one island");

        assertEquals(5, solver.numIslands(copy(new char[][] {
            {'1', '0', '1'},
            {'0', '1', '0'},
            {'1', '0', '1'}
        })), "diagonal not connected: 5 islands");

        assertEquals(1, solver.numIslands(copy(new char[][] {
            {'1', '1'},
            {'1', '1'}
        })), "full land 2x2");

        System.out.println();
        System.out.println("Passed: " + passed + "  Failed: " + failed);
        if (failed > 0) {
            System.exit(1);
        }
    }

    private static char[][] copy(char[][] grid) {
        char[][] next = new char[grid.length][];
        for (int i = 0; i < grid.length; i++) {
            next[i] = grid[i].clone();
        }
        return next;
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
