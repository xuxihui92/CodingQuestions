import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Assertion tests for BSTIterator.
 * Run via: ./run.sh
 */
public class BSTIteratorTest {
    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        // LeetCode 173 example
        TreeNode root = new TreeNode(7);
        root.left = new TreeNode(3);
        root.right = new TreeNode(15);
        root.right.left = new TreeNode(9);
        root.right.right = new TreeNode(20);

        BSTIterator it = new BSTIterator(root);
        assertEquals(3, it.next(), "next -> 3");
        assertEquals(7, it.next(), "next -> 7");
        assertTrue(it.hasNext(), "hasNext after 7");
        assertEquals(9, it.next(), "next -> 9");
        assertTrue(it.hasNext(), "hasNext after 9");
        assertEquals(15, it.next(), "next -> 15");
        assertEquals(20, it.next(), "next -> 20");
        assertFalse(it.hasNext(), "no more");

        // single node
        BSTIterator single = new BSTIterator(new TreeNode(1));
        assertTrue(single.hasNext(), "single hasNext");
        assertEquals(1, single.next(), "single next");
        assertFalse(single.hasNext(), "single exhausted");

        // only left chain: 3 -> 2 -> 1
        TreeNode leftOnly = new TreeNode(3);
        leftOnly.left = new TreeNode(2);
        leftOnly.left.left = new TreeNode(1);
        assertSequence(leftOnly, Arrays.asList(1, 2, 3), "left-skewed inorder");

        // only right chain: 1 -> 2 -> 3
        TreeNode rightOnly = new TreeNode(1);
        rightOnly.right = new TreeNode(2);
        rightOnly.right.right = new TreeNode(3);
        assertSequence(rightOnly, Arrays.asList(1, 2, 3), "right-skewed inorder");

        // null root
        BSTIterator empty = new BSTIterator(null);
        assertFalse(empty.hasNext(), "null root hasNext");

        // fuller tree inorder
        TreeNode full = new TreeNode(4);
        full.left = new TreeNode(2);
        full.right = new TreeNode(6);
        full.left.left = new TreeNode(1);
        full.left.right = new TreeNode(3);
        full.right.left = new TreeNode(5);
        full.right.right = new TreeNode(7);
        assertSequence(full, Arrays.asList(1, 2, 3, 4, 5, 6, 7), "full BST inorder");

        System.out.println();
        System.out.println("Passed: " + passed + "  Failed: " + failed);
        if (failed > 0) {
            System.exit(1);
        }
    }

    private static void assertSequence(TreeNode root, List<Integer> expected, String name) {
        BSTIterator it = new BSTIterator(root);
        List<Integer> actual = new ArrayList<>();
        while (it.hasNext()) {
            actual.add(it.next());
        }
        if (expected.equals(actual)) {
            pass(name, actual.toString());
        } else {
            fail(name, expected.toString(), actual.toString());
        }
    }

    private static void assertEquals(int expected, int actual, String name) {
        if (expected == actual) {
            pass(name, String.valueOf(actual));
        } else {
            fail(name, String.valueOf(expected), String.valueOf(actual));
        }
    }

    private static void assertTrue(boolean actual, String name) {
        if (actual) {
            pass(name, "true");
        } else {
            fail(name, "true", "false");
        }
    }

    private static void assertFalse(boolean actual, String name) {
        if (!actual) {
            pass(name, "false");
        } else {
            fail(name, "false", "true");
        }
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
