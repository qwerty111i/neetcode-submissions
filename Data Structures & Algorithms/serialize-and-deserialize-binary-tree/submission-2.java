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
        return buildString(root, sb).toString();
    }

    private StringBuilder buildString(TreeNode node, StringBuilder sb) {
        if (node == null) {
            sb.append("#,");
            return sb;
        }

        sb.append(node.val + ",");
        buildString(node.left, sb);
        buildString(node.right, sb);
        return sb;
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        String[] dataArr = data.split(",");
        idx = 0;
        return buildTree(dataArr);
    }

    private TreeNode buildTree(String[] dataArr) {
        if (dataArr[idx].equals("#")) {
            idx++;
            return null;
        }

        TreeNode node = new TreeNode();
        node.val = Integer.parseInt(dataArr[idx]);

        idx++;
        node.left = buildTree(dataArr);
        node.right = buildTree(dataArr);
        return node;
    }
}
