package com.mycompany.app.OOP;

public class Trees {
    // Definition for a binary tree node.
    public class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode() {}
        TreeNode(int val) { this.val = val; }
        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    void invertTreeHelper(TreeNode node) {
        if (node == null) {
            return;
        }
        // invert left child
        invertTree(node.left);
        // invert right child
        invertTree(node.right);

        //invert self = swap left child and right child
        TreeNode tmp = node.left;
        node.left = node.right;
        node.right = tmp;
        return;
    }

    public TreeNode invertTree(TreeNode root) {
        invertTreeHelper(root);
        return root;
    }

    int maxDepthHelper(TreeNode node, int currentDepth) {
        // once reached bottom, return the depth
        if (node == null) {
            return currentDepth;
        }

        // find maxDepth for left
        int maxDepthLeft = maxDepthHelper(node.left, currentDepth+1);
        // find maxDepth for right
        int maxDepthRight = maxDepthHelper(node.right, currentDepth+1);

        // return the greater, this way the returned value for each node is always the larger depth
        // -> in the end the returned depth will be the biggest
        return Math.max(maxDepthLeft, maxDepthRight);
    }

    public int maxDepth(TreeNode root) {
        return maxDepthHelper(root, 0);
    }

    class DiameterOfBinaryReturnValue {
        int currentMaxDiameter = 0;
        int maxDepth = 0;
    }
    void diameterOfBinaryTreeHelper(TreeNode node, int currentDepth, DiameterOfBinaryReturnValue returnValue) {
        // once reached bottom, return the depth
        if (node == null) {
            returnValue.maxDepth = currentDepth;
            return;
        }

        // find maxDepth for left
        diameterOfBinaryTreeHelper(node.left, currentDepth+1, returnValue);
        int maxDepthLeft = returnValue.maxDepth;
        // find maxDepth for right
        diameterOfBinaryTreeHelper(node.right, currentDepth+1, returnValue);
        int maxDepthRight = returnValue.maxDepth;

        // return
        int diameter = maxDepthLeft - currentDepth + maxDepthRight - currentDepth - 1;
        returnValue.currentMaxDiameter = Math.max(returnValue.currentMaxDiameter, diameter);
        returnValue.maxDepth = Math.max(maxDepthLeft, maxDepthRight);
        return;
    }

    public int diameterOfBinaryTree(TreeNode root) {
        DiameterOfBinaryReturnValue returnValue = new DiameterOfBinaryReturnValue();
        diameterOfBinaryTreeHelper(root, 0, returnValue);
        // minus 1 because for me diameter = number of nodes, but the problem asks for edges
        return returnValue.currentMaxDiameter - 1;
    }
}
