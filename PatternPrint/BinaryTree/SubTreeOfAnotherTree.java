public class SubTreeOfAnotherTree {
    static class Node{
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }

    }

    // step 2
    public static boolean isIdentical(Node node, Node subroot) {
        if(node == null && subroot== null) {
            return true;
        } else if(node == null || subroot == null || node.data != subroot.data ){
             return false;
        }

        if(isIdentical(node.left, subroot.left) != true) {
            return false;
        }
        if(isIdentical(node.right, subroot.right) != true) {
            return false;
        }
        return true;
    }

    // step 1
    // checking ki root me subroot  kaha par lie karta  ha 
    public static boolean  isSubTree(Node root, Node subroot) {
        if(root == null){
            return false;
        }

        if(root.data == subroot.data) { // match ho gaya ki subroot kaha par hai main root mai
            if(isIdentical(root, subroot) == true) { // checking ki root and subroot is identical or not
                return true;
            }
        }

        return isSubTree(root.left, subroot) || isSubTree(root.right, subroot); // checking ki kaha par subroot and main root match kar rahe ha(khonsi side me)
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


      /*
                  2
                 /  \
                4     5  
       */

       Node subRoot = new Node(2);
       subRoot.left = new Node(4);
       subRoot.right = new Node(5);

       System.err.println(isSubTree(root, subRoot));
       
    } 
}