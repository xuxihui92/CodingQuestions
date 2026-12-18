/**
 * Assertion tests for ValidateBSTSkeleton.
 * Run via: ./run.sh
 */
public class ValidateBSTTest {
    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        ValidateBSTSkeleton solver = new ValidateBSTSkeleton();

        ValidateBSTSkeleton.TreeNode a = new ValidateBSTSkeleton.TreeNode(5);
        a.left = new ValidateBSTSkeleton.TreeNode(1);
        a.right = new ValidateBSTSkeleton.TreeNode(7);
        assertTrue(solver.isValidBST(a), "simple valid BST");

        ValidateBSTSkeleton.TreeNode b = new ValidateBSTSkeleton.TreeNode(10);
        b.left = new ValidateBSTSkeleton.TreeNode(5);
        b.right = new ValidateBSTSkeleton.TreeNode(15);
        b.right.left = new ValidateBSTSkeleton.TreeNode(6);
        b.right.right = new ValidateBSTSkeleton.TreeNode(20);
        assertFalse(solver.isValidBST(b), "6 breaks left-bound of 15");

        assertTrue(solver.isValidBST(null), "empty tree");

        ValidateBSTSkeleton.TreeNode c = new ValidateBSTSkeleton.TreeNode(2);
        c.left = new ValidateBSTSkeleton.TreeNode(2);
        assertFalse(solver.isValidBST(c), "duplicate left child");

        ValidateBSTSkeleton.TreeNode d = new ValidateBSTSkeleton.TreeNode(1);
        d.right = new ValidateBSTSkeleton.TreeNode(2);
        d.right.right = new ValidateBSTSkeleton.TreeNode(3);
        assertTrue(solver.isValidBST(d), "right-skewed valid");

        ValidateBSTSkeleton.TreeNode e = new ValidateBSTSkeleton.TreeNode(2);
        e.right = new ValidateBSTSkeleton.TreeNode(2);
        assertFalse(solver.isValidBST(e), "duplicate right child");

        ValidateBSTSkeleton.TreeNode f = new ValidateBSTSkeleton.TreeNode(5);
        f.left = new ValidateBSTSkeleton.TreeNode(1);
        f.right = new ValidateBSTSkeleton.TreeNode(4);
        f.right.left = new ValidateBSTSkeleton.TreeNode(3);
        f.right.right = new ValidateBSTSkeleton.TreeNode(6);
        assertFalse(solver.isValidBST(f), "leetcode example invalid");

        ValidateBSTSkeleton.TreeNode g = new ValidateBSTSkeleton.TreeNode(Integer.MIN_VALUE);
        assertTrue(solver.isValidBST(g), "single MIN_VALUE node");

        ValidateBSTSkeleton.TreeNode h = new ValidateBSTSkeleton.TreeNode(Integer.MAX_VALUE);
        h.left = new ValidateBSTSkeleton.TreeNode(Integer.MAX_VALUE - 1);
        assertTrue(solver.isValidBST(h), "near MAX_VALUE valid");

        ValidateBSTSkeleton.TreeNode i = new ValidateBSTSkeleton.TreeNode(3);
        i.left = new ValidateBSTSkeleton.TreeNode(1);
        i.left.right = new ValidateBSTSkeleton.TreeNode(4); // 4 > root 3, invalid in left subtree
        assertFalse(solver.isValidBST(i), "left subtree violates root upper bound");

        System.out.println();
        System.out.println("Passed: " + passed + "  Failed: " + failed);
        if (failed > 0) {
            System.exit(1);
        }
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
