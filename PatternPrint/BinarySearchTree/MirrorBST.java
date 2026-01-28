public class MirrorBST {
    // Node class for BST
    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
        }
    }

    // second approach swapping
   public static Node createMirrorTreeBySwapping(Node root) {
    if(root == null) {
        return null ;
    }

    Node temp = root.left;
    root.left = root.right;
    root.right = temp;

    createMirrorTreeBySwapping(root.left);
    createMirrorTreeBySwapping(root.right);

    return root;
   }


    // first approach
    public static Node createMirrorTree(Node root){
        if(root == null){
            return null;
        }

        Node leftMirror = createMirrorTree(root.left);
        Node rightMirror = createMirrorTree(root.right);

        root.left = rightMirror;
        root.right = leftMirror;
    
        return root;

    }

    public static void preorder(Node root){
        if(root == null){
            return;
        }
        System.out.print(root.data+" ");
        preorder(root.left);
        preorder(root.right);

    }

    // Main method
    public static void main(String[] args) {
        /*
                   8
                  /  \
                 5    10
                / \     \
               3   6     11
      */
      Node root = new Node(8);
      root.left = new Node(5);
      root.right = new Node(10);
      root.left.left = new Node(3);
      root.left.right = new Node(6);
      root.right.right = new Node(11);

     
      /*
                   8
                  /  \
                 10    5
                /      / \
               11     6   3
               Mirror BST Tree
      */

      root = createMirrorTree(root);
      preorder(root);

    //   System.out.println();
    //   root = createMirrorTreeBySwapping(root);
    //   preorder(root);
}
}
