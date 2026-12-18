import java.util.ArrayDeque;
import java.util.Deque;

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
        this.val = val;
    }
}

/**
 * 【题目】二叉搜索树迭代器（Binary Search Tree Iterator，LeetCode 173）
 * 【要解决】实现一个 BST 迭代器，按中序（从小到大）依次返回下一个最小元素；
 *         next() / hasNext() 均摊 O(1)，额外空间 O(h)。
 * 【思路关键词】用栈模拟中序：构造时把根及左链压栈；next 弹出栈顶，若有右子树再压其左链。
 */
public class BSTIterator {
    private final Deque<TreeNode> stack = new ArrayDeque<>();

    public BSTIterator(TreeNode root) {
        pushLeft(root);
    }

    public int next() {
        TreeNode result = stack.pop();
        // 弹出当前节点后，下一段中序来自右子树的最左链
        if (result.right != null) {
            pushLeft(result.right);
        }
        return result.val;
    }

    public boolean hasNext() {
        return !stack.isEmpty();
    }

    /** 把 node 及其一路左孩子压栈，栈顶始终是当前子树的下一个最小节点。 */
    private void pushLeft(TreeNode node) {
        while (node != null) {
            stack.push(node);
            node = node.left;
        }
    }

    public static void main(String[] args) {
        //       7
        //      / \
        //     3   15
        //        /  \
        //       9    20
        TreeNode root = new TreeNode(7);
        root.left = new TreeNode(3);
        root.right = new TreeNode(15);
        root.right.left = new TreeNode(9);
        root.right.right = new TreeNode(20);

        BSTIterator it = new BSTIterator(root);
        System.out.println(it.next());    // 3
        System.out.println(it.next());    // 7
        System.out.println(it.hasNext()); // true
        System.out.println(it.next());    // 9
        System.out.println(it.hasNext()); // true
        System.out.println(it.next());    // 15
        System.out.println(it.next());    // 20
        System.out.println(it.hasNext()); // false
    }
}
