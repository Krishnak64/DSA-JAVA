
public class ReverseOddLevels {
   static class Node{
        int val;
        Node left, right;

        Node(int val) {
            this.val = val;
            this.left = null;
            this.right = null;
        }

    }
    public static void swapOddLevels(Node l,Node r, int parLevel) {
        if(l == null && r == null) {
            return ;
        }

        // level of curr is odd and left or right of curr not be null
        if(parLevel % 2 == 1) {
            int temp = l.val;
            l.val = r.val;
            r.val = temp;
        }

        // like two pointer approach
        swapOddLevels(l.left, r.right, parLevel + 1);
        swapOddLevels(l.right, r.left, parLevel + 1);

        return ;
    }
    public static Node reverseOddLevels(Node root) {
        if(root == null) {
            return null;
        }
        
        if(root.left == null && root.right == null) {
            return root;
        }
        swapOddLevels(root.left,root.right, 1);

        return root;
    }

    public static void preorder(Node root) {
        if(root == null ){
            return;
        }
        System.out.print(root.val +" ");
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

      reverseOddLevels(root);
      preorder(root);
    } 
}
