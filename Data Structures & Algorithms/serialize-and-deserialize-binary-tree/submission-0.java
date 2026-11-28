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

public class Codec {
    int idx;

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        StringBuilder sb = new StringBuilder();
        buildString(sb, root);
        return sb.toString();
    }

    public void buildString(StringBuilder s, TreeNode node) {
        if (node == null) {
            s.append("N,");
            return;
        }

        s.append(node.val).append(",");
        buildString(s, node.left);
        buildString(s, node.right);
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        idx = 0;

        String[] tokens = data.split(",");
        return buildTree(tokens);
    }

    public TreeNode buildTree(String[] tokens) {
        String val = tokens[idx];
        idx++;
        if (val.equals("N")) {
            return null;
        }

        TreeNode node = new TreeNode(Integer.parseInt(val));
        node.left = buildTree(tokens);
        node.right = buildTree(tokens);
        return node;
    }
}
