public class DiameterOfTree {
   static class Node{
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }

    }
    public static int height(Node root) {
        if(root == null) {
            return 0;
        }
        int lh = height(root.left);
        int rh = height(root.right);
        return  Math.max(lh, rh) + 1;

    }

    // Approach 1 --- > bad time and approach
    public static int diameter(Node root) { //O(N^2)
        if(root == null) {
            return 0;
        }

        int leftDiam = diameter(root.left); // diameter may exist in left root
        int leftHeight = height(root.left);

        int rightDiam = diameter(root.right); // diameter may exist in right root
        int rightHeight = height(root.right);

        int selfDiam = leftHeight + rightHeight + 1; // diameter passing from root

        return Math.max(selfDiam, Math.max(leftDiam, rightDiam));
    }
     

    // Approach 2 ---> best approch , height and diameter can be find simultaneously
    static class Info{
        // diameter and height 
        int diam;
        int ht;

        Info(int diam, int ht){
            this.diam = diam;
            this.ht = ht;
        }
    } 
    public static Info Diameter2(Node root){ //T.C -- > O(n)
        if(root == null) {
            return new Info(0,0);
        }  
        Info leftInfo = Diameter2(root.left);
        Info rightInfo = Diameter2(root.right);

        int ht = Math.max(leftInfo.ht, rightInfo.ht) + 1;

        int diam = Math.max(Math.max(leftInfo.diam, rightInfo.diam), leftInfo.ht + rightInfo.ht + 1);
        
        return new Info(diam, ht);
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

      System.out.println("Diameter  is : " + diameter(root));

      System.out.println("Diameter  is : " + Diameter2(root).diam);
    } 
}