
public class MinimumDistanceBetweenTwoNode {
    static class Node{
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }

    }

    public static Node lca2(Node root, int n1, int n2) {
        if(root == null) {
             return null;
        }
        if(root.data == n1 || root.data == n2) {
            return root;
        }

        Node leftLca = lca2(root.left, n1, n2);
        Node rightLca = lca2(root.right, n1, n2);

        // leftLca is available but rightLca is empty (it means both lies in left side)
        if(rightLca == null) {
            return leftLca;
        }

        // right is available but leftLca is empty(its means both lies in right side)
        if(leftLca == null){
            return rightLca;
        }

        // if means n1 and n2 lies in right and left side simultaneously
        return root;
    }

    public static int lcaDist(Node root, int n) {
        if(root == null) {
            return -1;
        }

        if(root.data == n) { // means n lies on root
            return 0;
        }

        int leftDist = lcaDist(root.left, n);
        int rightDist = lcaDist(root.right, n);

        if(leftDist == -1 && rightDist == -1) { // means does not exist
            return -1;
        } else if(leftDist == -1){ // means rightDist exist
            return rightDist + 1;
        } else {
            return leftDist + 1;
        }
    }

    public static int minDist(Node root, int n1, int n2) { 
        Node lca = lca2(root, n1, n2);
        int dist1 = lcaDist(lca, n1);
        int dist2 = lcaDist(lca, n2);

        return dist1 + dist2;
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

      int n1 = 4, n2 = 6;
      
      System.out.println(minDist(root, n1, n2));
    } 
}
