/**
 * 【题目】验证二叉搜索树（Validate Binary Search Tree，LeetCode 98）
 * 【要解决】判断一棵二叉树是否是合法 BST：左子树都 < 根 < 右子树，且左右子树也都是 BST。
 * 【思路关键词】带上下界 DFS；节点值必须落在 (lower, upper)；用 long 边界避免 MIN/MAX 撞车。
 */
public class ValidateBSTSkeleton {
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode(int val) { this.val = val; }
    }

    public boolean isValidBST(TreeNode root) {
        // 用 long 做开区间边界，避免 Integer 的 null 判断，也能覆盖 MIN/MAX_VALUE 节点
        return valid(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    // 节点值必须落在 (lower, upper) 开区间内；不允许重复值
    private boolean valid(TreeNode node, long lower, long upper) {
        if (node == null) {
            return true;
        }
        if (node.val <= lower || node.val >= upper) {
            return false;
        }
        return valid(node.left, lower, node.val) && valid(node.right, node.val, upper);
    }

    public static void main(String[] args) {
        ValidateBSTSkeleton solver = new ValidateBSTSkeleton();
        // valid: 5 / \ 1 7
        TreeNode a = new TreeNode(5);
        a.left = new TreeNode(1);
        a.right = new TreeNode(7);
        System.out.println(solver.isValidBST(a)); // 期望 true
        // invalid:
        //       10
        //      /  \
        //     5    15
        //         /  \
        //        6    20
        TreeNode b = new TreeNode(10);
        b.left = new TreeNode(5);
        b.right = new TreeNode(15);
        b.right.left = new TreeNode(6);
        b.right.right = new TreeNode(20);
        System.out.println(solver.isValidBST(b)); // 期望 false
        // empty tree
        System.out.println(solver.isValidBST(null)); // 期望 true
        // duplicate
        TreeNode c = new TreeNode(2);
        c.left = new TreeNode(2);
        System.out.println(solver.isValidBST(c)); // 期望 false
        // skewed but valid: 1 -> 2 -> 3
        TreeNode d = new TreeNode(1);
        d.right = new TreeNode(2);
        d.right.right = new TreeNode(3);
        System.out.println(solver.isValidBST(d)); // 期望 true
    }
}
