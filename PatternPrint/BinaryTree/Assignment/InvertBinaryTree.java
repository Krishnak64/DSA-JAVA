import javax.swing.tree.TreeNode;

public class InvertBinaryTree {
    static class Node{
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }

    }

    // Approach 2 --  swapping approach

    public static void swap(Node root) {
        if(root==null) return;
        Node temp = root.left;
        root.left = root.right;
        root.right = temp;

        swap(root.left);
        swap(root.right);
    }

    public static Node invertTree2(Node root) {
        swap(root);
        return root;
    }
   
    // Approach 1
    public static Node invertTree(Node root) {
        if(root==null) return root;
        Node l = root.left;
        Node r = root.right;
        root.left = invertTree(r);
        root.right = invertTree(l);
        return root;
    }
    public static void preorder(Node root) {
        if(root == null ){
            return;
        }
        System.out.print(root.data +" ");
        preorder(root.left);
        preorder(root.right);

    }
   
    public static void main(String [] args) {
     /*
                   1
                  /  \
                 2    3
                / \   / \
               4   5 6   7
      */

               // expected tree

      /*
                   1
                  /  \
                 3    2
                / \   / \
               7   6 5   4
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
    //   Node invertedTree = invertTree(root); // first approch

    //   preorder(invertedTree);

      System.out.println();

      Node invertedTree2 = invertTree2(root); // second approach

      preorder(invertedTree2);
    }
}
