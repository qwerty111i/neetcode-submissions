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
        buildString(root, sb);
        return sb.toString();
    }

    public void buildString(TreeNode node, StringBuilder sb) {
        if (node == null) {
            sb.append("#,");
            return;
        }

        sb.append(node.val + ",");
        buildString(node.left, sb);
        buildString(node.right, sb);
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        String[] dataArr = data.split(",");
        idx = 0;

        return buildTree(dataArr);
    }

    public TreeNode buildTree(String[] dataArr) {
        TreeNode head = new TreeNode();
        
        if (dataArr[idx].equals("#")) {
            idx++;
            return null;
        }
        
        head.val = Integer.parseInt(dataArr[idx]);
        idx++;

        head.left = buildTree(dataArr);
        head.right = buildTree(dataArr);

        return head;
    }
}
