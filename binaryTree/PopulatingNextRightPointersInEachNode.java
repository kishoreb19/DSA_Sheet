package binaryTree;

import java.util.LinkedList;
import java.util.Queue;

public class PopulatingNextRightPointersInEachNode {
    static class Node {
        public int val;
        public Node left;
        public Node right;
        public Node next;

        public Node() {}

        public Node(int _val) {
            val = _val;
        }

        public Node(int _val, Node _left, Node _right, Node _next) {
            val = _val;
            left = _left;
            right = _right;
            next = _next;
        }
    }

    //----------------------------------------------------------------------------------------
    void solve(Node root){
        if(root == null){
            return;
        }

        if(root.left != null && root.right != null){
            root.left.next = root.right;
            if(root.next != null){
                root.right.next = root.next.left;
            }
        }

        solve(root.left);
        solve(root.right);
        //Time  Complexity - O(N)
        //Space Complexity - O(LogN) [Since perfect binary tree] or O(N) [Worst]
    }
    public Node connect(Node root) {
        solve(root);
        return root;
    }


    //BFS with Queue
    public Node connect_2(Node root) {
        if (root == null) return root;

        Queue<Node> q = new LinkedList<>();
        q.add(root);
        q.add(null); // marker for end of level

        while (!q.isEmpty()) {
            Node curr = q.poll();

            if (curr == null) {
                // reached end of one level
                if (!q.isEmpty()) {
                    q.add(null); // marker for next level
                }
            } else {
                // link to next node (could be null if end of level)
                curr.next = q.peek();

                if (curr.left != null) q.add(curr.left);
                if (curr.right != null) q.add(curr.right);
            }
        }
        return root;
        //Time  Complexity - O(N)
        //Space Complexity - O(N)
    }
    //https://leetcode.com/problems/populating-next-right-pointers-in-each-node/description/
}
