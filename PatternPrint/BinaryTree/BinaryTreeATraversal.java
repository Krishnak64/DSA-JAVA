import java.util.*;
public class BinaryTreeATraversal {

    //T.C --> O(n)
 static class Node {
    int data;
    Node left;
    Node right;

    Node(int data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }
 }

 static class  BinaryTree{
    static int idx = -1; 
    public static Node buildTree(int [] nodes) {
        idx++;
        if(nodes[idx] == -1) {
            return null;
        }

        Node newNode = new Node(nodes[idx]);
        newNode.left = buildTree(nodes);
        newNode.right = buildTree(nodes);

        return newNode;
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

    // inOrder
    public static void inorder(Node root) {
        if(root == null ){
            return;
        }
        inorder(root.left);
        System.out.print(root.data +" ");
        inorder(root.right);

    }

    // PostOrder
    public static void PostOrder(Node root) {
        if(root == null ){
            return;
        }
        PostOrder(root.left);
        
        PostOrder(root.right);

        System.out.print(root.data +" ");

    }

    // Level Order Traversal

    public static void levelOrder(Node root) {
        if(root == null) {
            return;
        }

        Queue<Node> q = new LinkedList<>();
        q.add(root);
        q.add(null);

        while(!q.isEmpty()) {
            Node currNode = q.remove(); // removing element from queue
            if(currNode == null) {
                System.out.println(); // if currNode is null then give space to print line
                if(q.isEmpty()) { // null is the last element in the queue so stop it 
                    break;
                } else {
                    q.add(null);// add null at the last to determine when to give next line
                }
            } else { // currNode != null
                    System.out.print(currNode.data + " ");

                    // adding left and right in queue
                    if(currNode.left != null) {
                        q.add(currNode.left);
                    }

                    if(currNode.right != null) {
                        q.add(currNode.right);
                    }
            }

        }
    }
 }
    public static void main(String [] args) {
        int [] nodes = {1, 2, 4, -1, -1, 5, -1, -1, 3, -1, 6, -1, -1}; // -1 represent null node
        BinaryTree tree = new BinaryTree();
        Node root = tree.buildTree(nodes);
        System.out.println(root.data);

        System.out.println("preorder is : ");
        tree.preorder(root);

        System.out.println();

        System.out.println("inorder is : ");
        tree.inorder(root);

        System.out.println();

        System.out.println("PreOrder is : ");
        tree.PostOrder(root);

        System.out.println("levelOrder is : "); 
        tree.levelOrder(root);
    }
}