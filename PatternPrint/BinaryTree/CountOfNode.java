public class CountOfNode {
    static class Node{
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }

    }
    public static int countOFNode(Node root) {
        if(root == null) {
            return 0;
        }
        int lcount = countOFNode(root.left);
        int rcount = countOFNode(root.right);
        return  (lcount + rcount) + 1;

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

      System.out.println("no Of Node is : " + countOFNode(root));
    } 
}
