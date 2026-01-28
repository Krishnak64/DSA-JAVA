public class TransformToSumTree {static class Node{
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }

    }

    public static void preorder(Node root) {
        if(root == null ){
            return;
        }
        System.out.print(root.data +" ");
        preorder(root.left);
        preorder(root.right);

    }
   
    public static int transform(Node root) {

        if(root == null) {
            return 0;
        }
        int leftChild = transform(root.left); // reversing  original root val
        int rightChild = transform(root.right);

        int data = root.data;
        int newLeft = root.left == null ? 0 : root.left.data;
        int newRight = root.right == null ? 0 : root.right.data;

        root.data = newLeft + leftChild + newRight + rightChild;

        return data;
    }
    public static void main(String [] args) {
     /*
                   1
                  /  \
                 2    3
                / \   / \
               4   5 6   7

        expected sum tree is :

                   27
                  /  \
                 9    13
                / \   / \
               0   0 0   0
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
       
      transform(root);
      preorder(root);
      
    }
}
