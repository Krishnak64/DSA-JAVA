public class PrintInRage {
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

    public static void printInRange(Node root, int k1, int k2){
        if(root == null){
            return ;
        }
        if(root.data >= k1 && root.data <= k2){
            printInRange(root.left, k1, k2);
            System.out.print(root.data+ " ");
            printInRange(root.right, k1, k2);
        }
        else if(root.data < k1){
            printInRange(root.left, k1, k2);
        }
        else {
            printInRange(root.right, k1, k2);
        }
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
        int[] values = {8, 5, 3, 1, 4, 6, 10, 11, 14};
        Node root = null;

        for (int i = 0; i < values.length; i++) {
            root = insert(root, values[i]);  
        }

        inorder(root);  
        System.out.println();

        printInRange(root, 5 , 12);
    }
}
