public class DeleteLeafNodeWithValueAsX {
    static class Node{
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }

    }
    // half done by me and rest by g
    public static Node deleteLeaf(Node root, int x) {
    if (root == null)
        return null;

    // Recurse first
    root.left = deleteLeaf(root.left, x);
    root.right = deleteLeaf(root.right, x);

    // If it's a leaf node and data == x, delete it
    if (root.left == null && root.right == null && root.data == x) {
        return null;
    }

    return root;
}


    public static void preorder(Node root){
        if(root == null) {
            return;
        }

        System.out.print(root.data + " ");
        preorder(root.left);
        preorder(root.right);
    }
    public static void main(String [] args) {
     /*
                    1
                  /  \
                 2    3
                / \   / \
               4   5 6   4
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

      Node ans = deleteLeaf(root, 4);
      preorder(ans);
    } 
}
