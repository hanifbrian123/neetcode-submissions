/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    private Map<TreeNode, TreeNode> mapParent = new HashMap<>(); // Child -> Parent
    private TreeNode keyNode;
    public TreeNode deleteNode(TreeNode root, int key) {
        TreeNode dummy = new TreeNode(200000);
        dummy.left = root;
        mapParent.put(root, dummy);
        mappingAndSearch(root, key);

        if (keyNode == null) return root;


        TreeNode keyNodeParent = mapParent.get(keyNode);
        
        
        
        // debug
        // System.out.println(keyNodeParent.left == keyNode);
        // return root;



        if (keyNodeParent.left == keyNode) {
            keyNodeParent.left = keyNode.left;
            if (keyNode.right != null && keyNodeParent.left != null) {
                moveDown(keyNode.right, keyNodeParent.left);
            } else if (keyNode.right != null && keyNodeParent.left == null) {
                keyNodeParent.left = keyNode.right;
            }
        } else {
            keyNodeParent.right = keyNode.left;
            if (keyNode.right != null && keyNodeParent.right != null) {
                moveDown(keyNode.right, keyNodeParent.right);
            } else if (keyNode.right != null && keyNodeParent.right == null) {
                keyNodeParent.right = keyNode.right;
            }
        }
        return dummy.left;
    }

    private void mappingAndSearch(TreeNode node, int key) {
        if (node.val == key) {
            keyNode = node;
        }
        if (node.left != null) {
            mapParent.put(node.left, node);
            mappingAndSearch(node.left, key);
        }
        if (node.right != null) {
            mapParent.put(node.right, node);
            mappingAndSearch(node.right, key);
        }
    }

    private void moveDown(TreeNode node, TreeNode from) {
        if (from.right == null) {
            from.right = node;
            return;
        }
        moveDown(node, from.right);
    }
}