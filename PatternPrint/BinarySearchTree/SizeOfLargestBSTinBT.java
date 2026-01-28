
public class SizeOfLargestBSTinBT {
    // Node class for BST
    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
        }
    }

    public static class Info{
        boolean isBST;
        int size;
        int max;
        int min;

        public Info(boolean isBST, int size, int min, int max){
            this.isBST = isBST;
            this.size = size;
            this.max = max;
            this.min = min;
        }
    }

     public static int maxBST  = 0;
     public static int subTreeRoot = 0; // use to print root of a BST SUB   tree 

     public static Info largestBST(Node root){
        if(root == null){
            return new Info(true, 0, Integer.MAX_VALUE, Integer.MIN_VALUE);
        }

        Info leftInfo = largestBST(root.left);
        Info rightInfo = largestBST(root.right);
        // size
        int size = leftInfo.size + rightInfo.size + 1;
        //min value
        int min = Math.min(root.data, Math.min(leftInfo.min,rightInfo.min));
        // max value
        int max = Math.max(root.data, Math.max(leftInfo.max,rightInfo.max));

        // checking that BST is valid or not

        if(root.data <= leftInfo.max || root.data >= rightInfo.min){ // inValide condition
           return new Info(false, size, min, max);
        }

        if(leftInfo.isBST && rightInfo.isBST){ // valid find
            maxBST = Math.max(maxBST, size);
            subTreeRoot = root.data;
            return new Info(true, size, min, max);
        }

        return  new Info(false, size, min, max);
     }

    // Main method
    public static void main(String[] args) {
        /*
                  50
                 /  \
               30     60
               / \    /  \
              5   20 45    70
                           / \
                          65   80  

                  given BST        
              
         */
      Node root = new Node(50);
      root.left = new Node(30);
      root.left.left = new Node(5);
      root.left.right = new Node(20);

      root.right = new Node(60);
      root.right.left = new Node(45);
      root.right.right = new Node(70);
      root.right.right.left = new Node(65);
      root.right.right.right = new Node(80);

      /*
       
                   60
                  /   \
                45     70
                      /   \
                     65     80
                     
             expected BST : size = 5
       */

      Info info = largestBST(root);
      System.out.println("largest BST is = " + maxBST);
      System.out.println("main BST root is = " + subTreeRoot);

    }
}
