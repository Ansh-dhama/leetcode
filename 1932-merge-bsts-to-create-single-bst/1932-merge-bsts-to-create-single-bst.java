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
    Map<Integer , TreeNode> map;
    static class State{
        TreeNode root;
        long min;
        long max;
        State(TreeNode root , long min , long max){
            this.root = root;
            this.min = min;
            this.max=max;
        }
    }
    public TreeNode canMerge(List<TreeNode> trees) {
        map = new HashMap<>();
        Set<Integer> leafValues = new HashSet<>();
      if (trees.size() == 1) {
    return trees.get(0);
}
        for(int i =0;i<trees.size();i++){
            TreeNode curr =trees.get(i);
            map.put(curr.val , curr);
            collectLeaves(curr , leafValues);
        }

        TreeNode root = null;

        for(int i =0;i<trees.size();i++){
            TreeNode curr = trees.get(i);

            if(!leafValues.contains(curr.val)){

                if(root != null) return null;

                root = curr;
            }
        }

        if(root == null) return null;

        if(!mergeAndValidate(root )) return null;

        if (map.size() != 1) {
            return null;
        }

        return root;

    }
    private void collectLeaves(TreeNode root ,   Set<Integer> leafValues) {
        if(root == null) return;

        if(root.left == null && root.right == null){
            leafValues.add(root.val);
        }
        collectLeaves(root.left , leafValues);
        collectLeaves(root.right, leafValues);
    }

    private boolean mergeAndValidate(TreeNode root){
        Deque<State> stack = new ArrayDeque<>();

        stack.push(new State(root, Long.MIN_VALUE , Long.MAX_VALUE));

        while(!stack.isEmpty()){
            State curr = stack.pop();
            TreeNode node = curr.root;
            long min = curr.min;
            long max = curr.max;
            
            if (node.val <= min || node.val >= max) {
                return false;
            }
            
            if(node.left == null && node.right == null){
                TreeNode match = map.remove(node.val);

                if(match != null){
                     node.left = match.left;
                     node.right = match.right;
                }
            }
            if(node.right !=null){
                stack.push(new State(node.right , node.val , max));
            }
            if(node.left != null){
                stack.push(new State(node.left , min , node.val));
            }
        }
        return true;
    }
}