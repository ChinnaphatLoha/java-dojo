package com.leetcode.phase4_binarytree;

import com.leetcode.common.TreeNode;

public class KthSmallestElementInABST {
    private int count;
    private int result;
    public int kthSmallest(TreeNode root, int k) {
        count = k;
        inorder(root);
        return result;
    }
    private void inorder(TreeNode node) {
        if (node == null || count == 0) return;
        inorder(node.left);
        if (--count == 0) result = node.val;
        inorder(node.right);
    }
}