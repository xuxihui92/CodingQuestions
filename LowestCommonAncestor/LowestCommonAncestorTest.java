/**
 * Assertion tests for LowestCommonAncestor (BST version).
 * Run via: ./run.sh
 */
public class LowestCommonAncestorTest {
    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        LowestCommonAncestor sol = new LowestCommonAncestor();
        TreeNode root = buildLeetCodeTree();

        assertNode(6, sol.lowestCommonAncestor(root, root.left, root.right),
            "LCA(2, 8) = 6");
        assertNode(2, sol.lowestCommonAncestor(root, root.left, root.left.right),
            "LCA(2, 4) = 2");
        assertNode(4, sol.lowestCommonAncestor(root, root.left.right.left, root.left.right.right),
            "LCA(3, 5) = 4");
        assertNode(2, sol.lowestCommonAncestor(root, root.left.left, root.left.right.right),
            "LCA(0, 5) = 2");
        assertNode(6, sol.lowestCommonAncestor(root, root.left.right.left, root.right.right),
            "LCA(3, 9) = 6");
        assertNode(6, sol.lowestCommonAncestor(root, root, root.right),
            "LCA(root, 8) = 6");
        assertNode(8, sol.lowestCommonAncestor(root, root.right.left, root.right.right),
            "LCA(7, 9) = 8");

        // order of p/q should not matter
        assertNode(6, sol.lowestCommonAncestor(root, root.right, root.left),
            "LCA(8, 2) same as LCA(2, 8)");

        assertNull(sol.lowestCommonAncestor(null, root.left, root.right), "null root");
        assertNull(sol.lowestCommonAncestor(root, null, root.right), "null p");
        assertNull(sol.lowestCommonAncestor(root, root.left, null), "null q");

        // single node tree
        TreeNode single = new TreeNode(1);
        assertNode(1, sol.lowestCommonAncestor(single, single, single),
            "single node is LCA of itself");

        System.out.println();
        System.out.println("Passed: " + passed + "  Failed: " + failed);
        if (failed > 0) {
            System.exit(1);
        }
    }

    /** LeetCode 235 sample BST. */
    private static TreeNode buildLeetCodeTree() {
        TreeNode root = new TreeNode(6);
        root.left = new TreeNode(2);
        root.right = new TreeNode(8);
        root.left.left = new TreeNode(0);
        root.left.right = new TreeNode(4);
        root.left.right.left = new TreeNode(3);
        root.left.right.right = new TreeNode(5);
        root.right.left = new TreeNode(7);
        root.right.right = new TreeNode(9);
        return root;
    }

    private static void assertNode(int expectedVal, TreeNode actual, String name) {
        if (actual != null && actual.val == expectedVal) {
            pass(name, String.valueOf(actual.val));
        } else {
            fail(name, String.valueOf(expectedVal),
                actual == null ? "null" : String.valueOf(actual.val));
        }
    }

    private static void assertNull(TreeNode actual, String name) {
        if (actual == null) {
            pass(name, "null");
        } else {
            fail(name, "null", String.valueOf(actual.val));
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
