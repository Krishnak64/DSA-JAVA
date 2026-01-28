import java.util.ArrayList;

public class RootToLeafPath {
    // Node class for BST
    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
        }
    }

    // Function to insert a value in the BST
    public static Node insert(Node root, int val) {
        if (root == null) {
            // Base case: create new node if root is null
            return new Node(val);
        }

        if (val < root.data) {
            // Go to left subtree
            root.left = insert(root.left, val);
        } else {
            // Go to right subtree
            root.right = insert(root.right, val);
        }

        return root;
    }

    // Inorder traversal: Left, Root, Right (prints sorted order)
    public static void inorder(Node root) {
        if (root == null) {
            return;
        }
        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    public static void printPath(ArrayList<Integer> path){
        for(int i=0;i<path.size();i++){
            System.out.print(path.get(i)+ "->");
        }
            System.out.println("Null");
    }


    public static void printRoot2Leaf(Node root, ArrayList<Integer> path){
        if(root == null){
            return ;
        }

        path.add(root.data);
        if(root.left == null && root.right == null){
          printPath(path);
        }

        printRoot2Leaf(root.left, path);
        printRoot2Leaf(root.right, path);
        path.remove(path.size()-1); // backtracking (Important step)
    }

    // Main method
    public static void main(String[] args) {
        int[] values = {8, 5, 3, 1, 4, 6, 10, 11, 14};
        Node root = null;

        for (int i = 0; i < values.length; i++) {
            root = insert(root, values[i]); 
        }

        inorder(root);  // Expected Output: 1 2 3 4 5 7
        System.out.println();

        printRoot2Leaf(root, new ArrayList<>());
    }
}
