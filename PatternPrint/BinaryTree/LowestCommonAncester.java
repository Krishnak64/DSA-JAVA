
import java.util.*;

public class LowestCommonAncester {
    static class Node{
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }

    }

    // APPROACH 1 --> O(N)
    public static boolean getPath(Node root, int n, ArrayList<Node> path){
        if(root == null){
            return false;
        }

        path.add(root); // first add

        if(root.data == n){
            return true;
        }

        boolean foundLeft = getPath(root.left, n, path);
        boolean foundRight = getPath(root.right, n, path);
          if(foundLeft || foundRight) {
             return true;
        }

        path.remove(path.size()-1); // foundLeft and foundRight both are false means remove from the path (it is not the required data)

        return false;
    }
     // APPROACH 1 --> O(N)
    public static Node lca(Node root, int n1, int n2){ // T.C --> O(N)
        ArrayList<Node> path1 = new ArrayList<>();
        ArrayList<Node> path2 = new ArrayList<>();

        getPath(root, n1, path1);
        getPath(root, n2, path2);

        //last common ancestor

        int i=0;
        for(; i<path1.size() && i<path2.size(); i++){
            if(path1.get(i) != path2.get(i)) {
                break;
            }
        }

        
        Node lca = path1.get(i-1);  // contains the node of ith idx
        return lca;
    }

    // APPROACH 2--> best approach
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

      int n1 = 4, n2 = 5;
      System.out.println(lca(root, n1, n2).data);
      System.out.println(lca2(root, n1, n2).data);
    } 
}
