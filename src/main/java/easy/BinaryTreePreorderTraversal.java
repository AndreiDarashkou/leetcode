package easy;

import common.TreeNode;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class BinaryTreePreorderTraversal {

    public List<Integer> preorderTraversal(TreeNode root) {
        if (root == null) {
            return List.of();
        }
        List<Integer> traversalResult = new ArrayList<>();
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode node = root;
        while (node != null) {
            while (node != null) {
                traversalResult.add(node.val);
                if (node.right != null) {
                    stack.push(node.right);
                }
                node = node.left;
            }
            if (!stack.isEmpty()) {
                node = stack.pop();
            }
        }
        return traversalResult;
    }

    public List<Integer> preorderTraversalStack(TreeNode root) {
        if (root == null) {
            return List.of();
        }
        List<Integer> traversalResult = new ArrayList<>();
        Deque<TreeNode> stack = new ArrayDeque<>();
        stack.push(root);
        while (!stack.isEmpty()) {
            TreeNode node = stack.pop();
            traversalResult.add(node.val);
            if (node.right != null) {
                stack.push(node.right);
            }
            if (node.left != null) {
                stack.push(node.left);
            }
        }

        return traversalResult;
    }

    public List<Integer> preorderTraversalRecursion(TreeNode root) {
        List<Integer> traversalResult = new ArrayList<>();
        traverse(root, traversalResult);

        return traversalResult;
    }

    private void traverse(TreeNode node, List<Integer> result) {
        if (node != null) {
            result.add(node.val);
            traverse(node.left, result);
            traverse(node.right, result);
        }
    }

}
