/**
 * Assertion tests for CourseScheduleSkeleton.
 * Run via: ./run.sh
 */
public class CourseScheduleTest {
    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        CourseScheduleSkeleton solver = new CourseScheduleSkeleton();

        assertTrue(solver.canFinish(2, new int[][] {{1, 0}}),
            "two courses, one edge");
        assertFalse(solver.canFinish(2, new int[][] {{1, 0}, {0, 1}}),
            "two courses, cycle");
        assertTrue(solver.canFinish(3, new int[][] {}),
            "no prerequisites");
        assertTrue(solver.canFinish(5, new int[][] {{1, 0}, {2, 1}}),
            "linear chain among subset");
        assertTrue(solver.canFinish(4, new int[][] {{1, 0}, {2, 0}, {3, 1}, {3, 2}}),
            "diamond DAG");

        assertTrue(solver.canFinish(1, new int[][] {}),
            "single course");
        assertFalse(solver.canFinish(1, new int[][] {{0, 0}}),
            "self-loop");
        assertFalse(solver.canFinish(3, new int[][] {{0, 1}, {1, 2}, {2, 0}}),
            "triangle cycle");
        assertTrue(solver.canFinish(3, new int[][] {{1, 0}}),
            "disconnected courses still finishable");
        assertFalse(solver.canFinish(4, new int[][] {{1, 0}, {2, 3}, {3, 2}}),
            "one component has cycle");

        // reuse same solver instance across calls
        assertTrue(solver.canFinish(2, new int[][] {{1, 0}}),
            "reuse solver after previous calls");
        assertFalse(solver.canFinish(2, new int[][] {{1, 0}, {0, 1}}),
            "reuse solver detects cycle again");

        assertValidOrder(solver.findOrder(2, new int[][] {{1, 0}}),
            2, new int[][] {{1, 0}}, "findOrder: [0,1]");
        assertEmpty(solver.findOrder(2, new int[][] {{1, 0}, {0, 1}}),
            "findOrder: cycle returns empty");
        assertValidOrder(solver.findOrder(4, new int[][] {{1, 0}, {2, 0}, {3, 1}, {3, 2}}),
            4, new int[][] {{1, 0}, {2, 0}, {3, 1}, {3, 2}}, "findOrder: diamond");
        assertValidOrder(solver.findOrder(3, new int[][] {}),
            3, new int[][] {}, "findOrder: no edges");

        System.out.println();
        System.out.println("Passed: " + passed + "  Failed: " + failed);
        if (failed > 0) {
            System.exit(1);
        }
    }

    private static void assertEmpty(int[] order, String name) {
        if (order.length == 0) {
            passed++;
            System.out.println("PASS  " + name + "  => []");
        } else {
            failed++;
            System.out.println("FAIL  " + name + "  expected=[] actual=" + java.util.Arrays.toString(order));
        }
    }

    private static void assertValidOrder(int[] order, int numCourses, int[][] prerequisites, String name) {
        if (order.length != numCourses) {
            failed++;
            System.out.println("FAIL  " + name + "  bad length actual=" + java.util.Arrays.toString(order));
            return;
        }
        boolean[] seen = new boolean[numCourses];
        int[] index = new int[numCourses];
        for (int i = 0; i < order.length; i++) {
            int course = order[i];
            if (course < 0 || course >= numCourses || seen[course]) {
                failed++;
                System.out.println("FAIL  " + name + "  invalid course in " + java.util.Arrays.toString(order));
                return;
            }
            seen[course] = true;
            index[course] = i;
        }
        for (int[] edge : prerequisites) {
            int a = edge[0];
            int b = edge[1];
            // b must come before a
            if (index[b] >= index[a]) {
                failed++;
                System.out.println("FAIL  " + name + "  prereq violated in " + java.util.Arrays.toString(order));
                return;
            }
        }
        passed++;
        System.out.println("PASS  " + name + "  => " + java.util.Arrays.toString(order));
    }

    private static void assertTrue(boolean actual, String name) {
        if (actual) {
            passed++;
            System.out.println("PASS  " + name + "  => true");
        } else {
            failed++;
            System.out.println("FAIL  " + name + "  expected=true actual=false");
        }
    }

    private static void assertFalse(boolean actual, String name) {
        if (!actual) {
            passed++;
            System.out.println("PASS  " + name + "  => false");
        } else {
            failed++;
            System.out.println("FAIL  " + name + "  expected=false actual=true");
        }
    }
}
