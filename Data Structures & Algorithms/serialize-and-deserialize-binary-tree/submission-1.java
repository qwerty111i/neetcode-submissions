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
            return sb.append("#,");
        }

        sb.append(node.val + ",");
        buildString(node.left, sb);
        buildString(node.right, sb);
        return sb;
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        idx = 0;
        String[] dataArr = data.split(",");
        return buildTree(dataArr);
    }

    private TreeNode buildTree(String[] dataArr) {
        String val = dataArr[idx];
        idx++;

        if (val.equals("#")) return null;
        TreeNode node = new TreeNode(Integer.parseInt(val));
        node.left = buildTree(dataArr);
        node.right = buildTree(dataArr);
        return node;
    }
}
