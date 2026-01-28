public class PrefixSum {
    static class Node {
        Node [] children = new Node[26];
        boolean eow = false;
        int freq;

        Node() {
            for(int i=0;i<children.length;i++) {
                children[i] = null;
            }
            freq++;
        }
    }

    public static Node root = new Node();

    public static void insert(String word) {
        Node curr = root;
        for(int i=0;i<word.length();i++){
            int idx = word.charAt(i) -'a';
            if(curr.children[idx] == null) {
                curr.children[idx] = new Node();
            } else {
                curr.children[idx].freq++;
            }
            curr = curr.children[idx]; 
        } 
        curr.eow = true;
    }

    public static void findPath(Node root, String ans) { //  T.C -- O(L)
        if(root == null) {
            return ;
        }

        if(root.freq == 1) {
            System.err.println(ans);
            return;
        }

        for(int i=0;i<26;i++) {
           if(root.children[i] != null) {
            findPath(root.children[i], ans+(char)(i+'a'));
           }
        }
    }
    public static void main(String [] args) {
        String [] arr = {"zebra","dog","duck","dove"};
        // insertion 
        for(int i=0;i<arr.length;i++) {
            insert(arr[i]);
        }

        root.freq = -1;
        findPath(root, "");
    }
}
