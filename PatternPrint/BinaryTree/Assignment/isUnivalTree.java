
public class isUnivalTree {
    static class Node{
        int val;
        Node left, right;

        Node(int val) {
            this.val = val;
            this.left = null;
            this.right = null;
        }

    }

    // step 2

    public static boolean univalTree(Node root, int data) {
        if(root == null) return true;
        if(root.val != data) return false;
 
        return univalTree(root.left, data) && univalTree(root.right, data);
    }
    //step 1
    public static boolean isUnivalTree(Node root, int data) {
        if(root == null) return true;

        return univalTree(root, data);
    }
    
    public static void main(String [] args) {
     /*
                    1
                  /  \
                 1    1
                / \   / \
               1   1 1   1
      */
      
      Node root = new Node(1);
      Node a = new Node(1);
      Node b = new Node(1);
      root.left = a;
      root.right = b;
      Node c = new Node(1);
      Node d = new Node(1);
      a.left = c;
      a.right = d;
      Node e = new Node(1);
      Node f = new Node(1);
      b.left = e;
      b.right = f;

      int data  =  root.val;
      System.out.println(isUnivalTree(root, data));
    } 
    
}
