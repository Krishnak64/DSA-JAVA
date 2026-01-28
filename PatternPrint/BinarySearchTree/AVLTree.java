public class AVLTree {
    static class Node{
        int data;
        int height;
        Node left, right;

        Node(int data){
            this.data = data;
            height = 1;
        }
    }

    public static Node root;

    public static int height(Node root){
        if(root == null){
            return 0;
        }

        return root.height;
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

    // Right rotate subtree rooted with y
    public static Node rightRotate(Node y){
        Node x = y.left;
        Node T2 = x.right;

        //Perform roataion
        x.right = y;
        y.left = T2;

        //Update heights
        y.height = Math.max(height(y.left), height(y.right)) + 1;
        x.height = Math.max(height(x.left), height(x.right)) + 1;
        //Retur new root
        return x;
    }

    // left rotation subtree rootrd with x
    public static Node leftRotate(Node x) {
        Node y = x.right;
        Node T2 = y.left;

        //Perform rotation 
        y.left = x;
        x.right = T2;

        //Update heights
        x.height = Math.max(height(x.left), height(x.right)) + 1;
        y.height = Math.max(height(y.left), height(y.right)) + 1;
        //return new root
        return y;
    }

    public static int getBalance(Node root){
        if (root == null){
            return 0;
        }
        return height(root.left) - height(root.right);
    }

    public static Node insert(Node root, int key){
        if(root == null){
            root = new Node(key);
            return root;
        }

        if(key < root.data)
            root.left = insert(root.left, key);
        else if(key > root.data)
            root.right = insert(root.right, key);
        else 
            return root; // duplicate keys not allowed    
        
        //update root height
        root.height = 1 + Math.max(height(root.left),height(root.right));    

        //Get root's balance factor
        int bf = getBalance(root);

        // Left left case
        if(bf > 1 && key < root.left.data)
           return rightRotate(root);
        
           
        //Right Right case
        if(bf < -1 && key > root.right.data) // key is smaller then root.right.data and connected atleft side of root
           return leftRotate(root);
           
        // Left Right Case
        if(bf > 1 && key  > root.left.data){ // key is larger then root.left.data and connected to right of the root
           root.left = leftRotate(root.left);
           return rightRotate(root); 
        }
           
           
        // Right Left Case
        if(bf < -1 && key < root.right.data){ // key is smaller then root.right.data and connected at left side of root
           root.right = rightRotate (root.right);
           return leftRotate(root);  
        }
        return root; //returned if AVL is balanced
           
    }
    public static void main(String[] args){
        root = insert(root, 10);
        root = insert(root, 20);
        root = insert(root, 30);
        root = insert(root, 40);
        root = insert(root, 50);
        root = insert(root, 25);

        /*
           AVL Tree
                     30
                    /   \
                   20    40
                   / \     \
                  10  25    50  
         */
        preorder(root);

    }
}
