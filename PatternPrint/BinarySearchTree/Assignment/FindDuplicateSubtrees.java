import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class FindDuplicateSubtrees {
    // Node class for BST
    static class Node {
        int val;
        Node left;
        Node right;

        Node(int val) {
            this.val = val;
        }
    }

    public static String rec(Node curr, HashMap<String, Integer> mp, List<Node> ans) {

        if(curr == null) {
            return "_";
        }

        String leftPart = rec(curr.left, mp, ans);

        String rightPart = rec(curr.right, mp, ans);

        String st = Integer.toString(curr.val) + "#" + leftPart + "#" + rightPart;

        if(mp.containsKey(st)) {
            if(mp.get(st) == 1) {
                ans.add(curr);
            }

            mp.put(st, mp.get(st) + 1);
        } else {
            mp.put(st, 1);
        }

        return st;

    }

    public static List<Node> findDuplicateSubtrees(Node root) { // T.C - O(N) AND S.C - O(N)
        List<Node> ans = new ArrayList<>();
        HashMap<String, Integer> mp = new HashMap<>();
        
        rec(root, mp, ans);

        // Print duplicate subtree roots
        System.out.print("Duplicate subtree roots: ");
        for (Node node : ans) {
            System.out.print(node.val + " ");
        }
        System.out.println();
        
        return ans;
        
    }

    // Main method
    public static void main(String[] args) {
        /*
                   8
                  /  \
                 10    10
                / \     \
               3   11     11

               ans = 11
      */
      Node root = new Node(8);
      root.left = new Node(10);
      root.right = new Node(10);
      root.left.left = new Node(3);
      root.left.right = new Node(11);
      root.right.right = new Node(11);

    findDuplicateSubtrees(root);
}
}
