package easy;

import common.TreeNode;

public class SameTree {

    public boolean isSameTree(TreeNode p, TreeNode q) {
        return traverseAndCompare(p, q);
    }

    private boolean traverseAndCompare(TreeNode one, TreeNode two) {
        if (one == null || two == null) {
            return one == two; //both null -> true, otherwise false
        }
        return one.val == two.val &&
               traverseAndCompare(one.left, two.left) &&
               traverseAndCompare(one.right, two.right);
    }
}
