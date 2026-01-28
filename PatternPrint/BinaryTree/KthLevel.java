public class KthLevel {
    static class Node{
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }

    }
    public static void kthLevel(Node root, int level, int k){
          if(root == null) {
            return;
          }
          if(level == k) {
            System.out.print(root.data +" ");
            return;
          }

          kthLevel(root.left, level+1, k);
          kthLevel(root.right, level+1, k);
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

      kthLevel(root, 1, 3);
    } 
}
