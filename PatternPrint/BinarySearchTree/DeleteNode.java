public class DeleteNode {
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

    // deleting
    public static Node delete(Node root, int val){
        if(root.data < val){
           root.right = delete(root.right, val);
        } else if(root.data > val) {
            root.left = delete(root.left, val);
        }

        else{ // voila
            // case 1 - leaf node
            if(root.left == null && root.right == null){
                return null; // return null to the root
            }

            //case 2 - single child
            if(root.left == null){
                return root.right;
            }
            else if(root.right == null){
                return root.left;
            }

            //case 3 - both children
            Node IS = findInorderSuccessor(root.right);
            root.data = IS.data;
            root.right = delete(root.right, IS.data);

        }
        return root;
    }

    public static Node findInorderSuccessor(Node root){
        while(root.left != null){
            root = root.left;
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
        int[] values = {8, 5, 3, 1, 4, 6, 10, 11, 14};
        Node root = null;

        for (int i = 0; i < values.length; i++) {
            root = insert(root, values[i]);  
        }

        inorder(root);  // Expected Output: 1 2 3 4 5 7
        System.out.println();

        delete(root, 1);
        System.out.println();

        inorder(root); 
    }
}
