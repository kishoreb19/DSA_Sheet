package binaryTree;

import java.util.*;

public class MaximumWidthofBinaryTree {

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
    //--------------------------------------------------------
    class Pair{
        TreeNode node;
        int idx;

        public Pair(TreeNode node, int idx){
            this.node = node;
            this.idx = idx;
        }
    }
    public int widthOfBinaryTree(TreeNode root) {
        Queue<Pair> q = new LinkedList<>();
        int max = 0;

        q.add(new Pair(root,1));

        while(!q.isEmpty()){

            int size  = q.size();
            int start = 0, end =0;

            for(int i=0; i<size; i++){
                Pair p = q.poll();
                TreeNode curr = p.node;
                int index = p.idx;

                if(i == 0){//Mark index of first node in the level
                    start = index;
                }

                if(i == size-1){//Mark index of last index in the level
                    end = index;
                }

                if(curr.left != null){
                    q.add(new Pair(curr.left, 2*index));
                }

                if(curr.right != null){
                    q.add(new Pair(curr.right, 2*index + 1));
                }
            }
            max = Math.max(max, end - start + 1);
        }
        return max;
        //Time  Complexity - O(N)
        //Space Complexity - O(N)
    }
    //https://leetcode.com/problems/maximum-width-of-binary-tree/
}
