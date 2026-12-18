class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
        this.val = val;
    }
}

/**
 * 【题目】二叉搜索树的最近公共祖先（Lowest Common Ancestor of a BST，LeetCode 235）
 * 【要解决】在 BST 中找节点 p、q 的最近公共祖先（可以是自身）。
 * 【思路关键词】利用左小右大：都小走左、都大走右，否则当前就是分叉点/LCA；迭代 O(h)/O(1)。
 */
public class LowestCommonAncestor {
    /** 假设 p、q 都在树中。 */
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null || p == null || q == null) {
            return null;
        }

        TreeNode current = root;
        while (current != null) {
            if (p.val < current.val && q.val < current.val) {
                current = current.left;
            } else if (p.val > current.val && q.val > current.val) {
                current = current.right;
            } else {
                return current; // 分叉点，或 current 本身就是 p/q
            }
        }
        return null;
    }

    public static void main(String[] args) {
        //        6
        //       / \
        //      2   8
        //     / \ / \
        //    0  4 7  9
        //      / \
        //     3   5
        TreeNode root = new TreeNode(6);
        root.left = new TreeNode(2);
        root.right = new TreeNode(8);
        root.left.left = new TreeNode(0);
        root.left.right = new TreeNode(4);
        root.left.right.left = new TreeNode(3);
        root.left.right.right = new TreeNode(5);
        root.right.left = new TreeNode(7);
        root.right.right = new TreeNode(9);

        LowestCommonAncestor sol = new LowestCommonAncestor();
        TreeNode ans1 = sol.lowestCommonAncestor(root, root.left, root.right); // 2, 8 -> 6
        System.out.println(ans1 == null ? null : ans1.val); // 期望 6
        TreeNode ans2 = sol.lowestCommonAncestor(root, root.left, root.left.right); // 2, 4 -> 2
        System.out.println(ans2 == null ? null : ans2.val); // 期望 2
    }
}
