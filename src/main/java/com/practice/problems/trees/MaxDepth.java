package com.practice.problems.trees;

import com.practice.util.Printer;
import com.practice.util.TreeNode;

/** Maximum depth of a binary tree. DFS, O(n). */
public class MaxDepth {

    public int maxDepth(TreeNode root) {
        if (root == null) return 0;
        return 1 + Math.max(maxDepth(root.left), maxDepth(root.right));
    }

    public static void main(String[] args) {
        Printer.check("depth", 3, new MaxDepth().maxDepth(TreeNode.of(3, 9, 20, null, null, 15, 7)));
    }
}
