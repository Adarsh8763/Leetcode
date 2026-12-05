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

 // ======= DFS =======
class Solution {
    public List<List<Integer>> verticalTraversal(TreeNode root) {
        List<List<Integer>> res = new ArrayList<>();
        
        if(root == null) return res;

        TreeMap<Integer, TreeMap<Integer, ArrayList<Integer>>> map = new TreeMap<>();
        dfs(root, res, map, 0, 0);

        for(int col : map.keySet()){
            ArrayList<Integer> list = new ArrayList<>();

            for(int lvl : map.get(col).keySet()){
                ArrayList<Integer> subList = map.get(col).get(lvl);
                Collections.sort(subList);
                // Adds all elems of subList inside the list
                list.addAll(subList);
            }

            res.add(list);
        }

        return res;
    }

    public void dfs(TreeNode root, List<List<Integer>> res, TreeMap<Integer, TreeMap<Integer, ArrayList<Integer>>> map, int col, int lvl){
        if(root == null) return;

        if(!map.containsKey(col)){
            map.put(col, new TreeMap<Integer, ArrayList<Integer>>());
        }
        if(!map.get(col).containsKey(lvl)){
            map.get(col).put(lvl, new ArrayList<Integer>());
        }
        map.get(col).get(lvl).add(root.val);

        dfs(root.left, res, map, col-1, lvl+1);
        dfs(root.right, res, map, col+1, lvl+1);

        return;
    }
}