import java.util.ArrayList;

public class ValideBST{

    // v.v important for interview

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
            root.left = insert(root.left, val );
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

    // approach 2

    public static void inorderSort(Node root, ArrayList<Integer> sort) {
        if(root == null) {
            return ;
        }
        inorderSort(root.left, sort);
        sort.add(root.data);
        inorderSort(root.right, sort);
    }

    public static boolean ValidBST(Node root) { // O(N )
        ArrayList<Integer> sort = new ArrayList<>();
        inorderSort(root, sort); 
        for (int i = 1; i < sort.size(); i++) {
            if (sort.get(i) <= sort.get(i - 1)) { // determing that it is sorted or not
                return false; // Found an element smaller than its predecessor
            }
        }
        return true;
    }

    // approach 1
    public static boolean isValidBST(Node root, Node min, Node max){
        if(root == null){
            return true;
        }

        if(min != null && root.data <= min.data){  
            return false;
        }

        else if(max != null && root.data >= max.data){
            return false;
        }

        return isValidBST(root.left, min, root) && isValidBST(root.right ,root, max);
    }

    // Main method
    public static void main(String[] args) {
        int[] values = {5, 1, 3, 4, 2, 7};
        Node root = null;

        for (int i = 0; i < values.length; i++) {
            root = insert(root, values[i]); 
        }

         // first approach

        inorder(root);  // Expected Output: 1 2 3 4 5 7
        System.out.println();
        System.out.println("first approach ans is : ");

        if(isValidBST(root, null, null)){
            System.out.println("Valid");
        } else {
            System.out.println("Not Valid");  
        }

        // second approach

        System.err.println("second approach ans is : " +ValidBST(root));
    }
}