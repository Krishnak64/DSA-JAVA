public class SorteddArrayToBalancedBST {
    // Node class for BST
    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
        }
    }

    // preorder
    public static void preorder(Node root) {
        if(root == null ){
            return;
        }
        System.out.print(root.data +" ");
        preorder(root.left);
        preorder(root.right);

    }
    //logic given by maam solved by me
    public static Node sortedBalancedTree(int[] arr, int start, int end){ // O(N)
        if(start > end) {// invalid  
            return null;
        }
        int mid = start + (end - start)/2;

        Node root = new Node(arr[mid]);

        root.left = sortedBalancedTree(arr, start, mid - 1);
        root.right = sortedBalancedTree(arr, mid + 1, end);

        return root;
    }

    // Main method
    public static void main(String[] args) {
        int[] values = {3, 5, 6, 8, 10, 11, 12};
        Node root = null;

        int start = 0;
        int end = values.length-1;

       Node root1 =  sortedBalancedTree(values, start, end);

       System.out.println("Expected Tree");
        preorder(root1);  // Expected Output: 1 2 3 4 5 7
        System.out.println();
    }
}
