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
    int maxDia = 0;
    public int diameterOfBinaryTree(TreeNode root) {
        findHeight(root);
        return maxDia;
    }

    public int findHeight(TreeNode root) {
        if(root == null) return 0;

        int lh = findHeight(root.left);
        int rh = findHeight(root.right);

        maxDia = Math.max(maxDia, lh+rh);

        return 1 + Math.max(lh, rh);
    }
    
}


// ========== Leet-1522 Diameter of N-ary tree =========
// class Solution {
//     int maxDia = 0;
//     public int diameterOfBinaryTree(TreeNode root) {
//         findHeight(root);
//         return maxDia;
//     }

//     public int findHeight(TreeNode root) {
//         if(root == null) return 0;

//         int h1 = 0;
//         int h2 = 0;
//         for(TreeNode node : root.children){
//             int ht = findHeight(node);
//             if(ht >= h1){
//                 h2 = h1;
//                 h1 = ht;
//             }
//             else if(ht > h2){
//                 h2 = ht;
//             }
//         }
//         maxDia = Math.max(maxDia, h1+h2);

//         return 1 + Math.max(h1, h2);
//     }
// }