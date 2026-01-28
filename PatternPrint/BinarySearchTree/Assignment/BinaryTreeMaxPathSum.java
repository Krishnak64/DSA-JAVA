import javax.swing.tree.TreeNode;

public class BinaryTreeMaxPathSum {
    static class Node{
        int val;
        Node left, right;

        Node(int val) {
            this.val = val;
            this.left = null;
            this.right = null;
        }

    }
    static int ans = 0;
    static  int rec (Node curr) {
        if(curr == null) {
            return 0;
        }

        int leftSum = Math.max(0, rec(curr.left));
        int rightSum = Math.max(0, rec(curr.right));

        ans = Math.max(ans, curr.val + leftSum + rightSum);

        return curr.val + Math.max(leftSum, rightSum);
    }

    public static int maxPathSum(Node root) {
        ans = root.val;
        rec(root);
        return ans;
    }
    public static void main(String [] args) {
     /*
                    1
                  /  \
                 2    3
                / \   / \
               4   5 6   4

               find max subTree sum without cut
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
      Node f = new Node(4);
      b.left = e;
      b.right = f;

      int maxSum = maxPathSum(root);

      System.err.println("maxSum : " + maxSum);
    } 
}