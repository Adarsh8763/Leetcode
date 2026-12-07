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

//  // ==== TC-O(n+k) (as both bfs traversal and reversing are sequential operations) =====
// class Solution {
//     public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
//         List<List<Integer>> res = new ArrayList<>();
//         if(root == null) return res;

//         Queue<TreeNode> q = new LinkedList<>();
//         q.offer(root);
//         int lvl = 0;

//         while(!q.isEmpty()){
//             List<Integer> lvlElems = new ArrayList<>();
//             int currSize = q.size();
            
//             // BFS Traversal - O(n)
//             for(int i=0; i<currSize; i++){
//                 TreeNode node = q.poll();
//                 lvlElems.add(node.val);

//                 if(node.left != null){
//                     q.offer(node.left);
//                 }
//                 if(node.right != null){
//                     q.offer(node.right);
//                 }
//             }

//             if(lvl % 2 == 0){
//                 res.add(lvlElems);
//             }
//             else{
//                 // Reversing - O(n)
//                 Collections.reverse(lvlElems);
//                 res.add(lvlElems);
//             }
//             lvl++;
//         }

//         return res;
//     }
// }


 // ========= Optimized - TC-O(n) =========
class Solution {
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> res = new LinkedList<>();
        if(root == null) return res;

        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);
        int lvl = 0;

        while(!q.isEmpty()){
            List<Integer> lvlElems = new ArrayList<>();
            int currSize = q.size();
            
            // BFS Traversal - O(n)
            for(int i=0; i<currSize; i++){
                TreeNode node = q.poll();

                if(lvl % 2 == 0){
                    lvlElems.add(node.val);
                }
                else{
                    lvlElems.addFirst(node.val);
                }

                if(node.left != null){
                    q.offer(node.left);
                }
                if(node.right != null){
                    q.offer(node.right);
                }
            }

            res.add(lvlElems);
            lvl++;
        }

        return res;
    }
}