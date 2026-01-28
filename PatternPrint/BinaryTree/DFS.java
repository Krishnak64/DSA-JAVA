import java.util.*;

import javax.swing.tree.TreeNode;

public class DFS {
    static class Node{
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }

    }
    
    // BFS
        public static int minDepth(Node root) {
        if (root == null) return 0;

        Queue<Node> q = new LinkedList<>();
        q.add(root);
        int depth = 1;

        while (!q.isEmpty()) {
            int size = q.size();
            for (int i = 0; i < size; i++) {
                Node curr = q.poll();

                // Found a leaf
                if (curr.left == null && curr.right == null) {
                    return depth;
                }

                if (curr.left != null) q.add(curr.left);
                if (curr.right != null) q.add(curr.right);
            }
            depth++;
        }

        return depth; // Should never reach here
    }
    public static void main(String [] args) {
     /*
                   1
                  /  \
                 2    3
                / \   / \
               4   5 6   7
      */
      Node root = new Node(1);
      Node a = new Node(2);
      Node b = new Node(3);
      root.left = a;
      root.right = b;
      Node c = new Node(4);
      Node d = new Node(5);
      a.left = c;
      a.right = d;
      Node e = new Node(6);
      Node f = new Node(7);
      b.left = e;
      b.right = f;

      System.err.println(minDepth(root));
    } 
}
