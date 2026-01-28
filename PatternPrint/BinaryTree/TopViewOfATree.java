import java.util.*;
public class TopViewOfATree {
   
    static class Node{
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }

    }

      static class Info{
        Node node;
        int hd; // horizontal distance

        public Info(Node node, int hd){
            this.node = node;
            this.hd = hd;
        }
      }

      public static void topView(Node root) {
        // Level Order
        Queue<Info> q = new LinkedList<>();
        HashMap<Integer,Node> map = new HashMap<>();

        int min = 0, max = 0;
        q.add(new Info(root, 0)); // bydefault horizontal distannce of root is 0
        q.add(null);

        while(!q.isEmpty()) {
            Info curr = q.remove();
            if(curr == null) {
                if(q.isEmpty()) {
                    break;
                } else {
                    q.add(null);
                }
            } 
             else {
  
                 if(!map.containsKey(curr.hd)) { // first time my hd is occuring
               map.put(curr.hd, curr.node);
            }

            // left exist
            if(curr.node.left != null) {
                q.add(new Info(curr.node.left, curr.hd-1));
                min = Math.min(min, curr.hd - 1);  // help to determine priintting loop starting point
            }

            // right exist
            if(curr.node.right != null) {
                q.add(new Info(curr.node.right, curr.hd+1));
                max = Math.max(max, curr.hd + 1); // help to determine printing loop ending point
            }
          } 
        }   

            //printing map value
            for(int i=min; i<=max; i++) {
                System.out.print(map.get(i).data + " ");
            }
            
            System.out.println();
         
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

      topView(root);
    } 
}
    

