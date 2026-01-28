public class SearchaBST {
    // Node class for BST
    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
        }
    }

    // searching in a BST
    public static boolean searchBST(Node root, int val){
        if(root == null) {
            return false;
        }
        if(root.data == val) {
            return true;
        }
       if(val < root.data) {
         return searchBST(root.left, val);
       }
       else {
        return searchBST(root.right, val);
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

    // Main method
    public static void main(String[] args) {
        int[] values = {5, 1, 3, 4, 2, 7};
        Node root = null;

        for (int i = 0; i < values.length; i++) {
            root = insert(root, values[i]); 
        }

        inorder(root);  // Expected Output: 1 2 3 4 5 7
        System.out.println();
        if(searchBST(root, 4)){
            System.out.println(" value found");
        } else {
            System.out.println("not found ");
        }
    }
}
