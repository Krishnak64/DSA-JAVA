public class UniqueSubString {
    static class Node {
        Node [] children = new Node [26]; // storing lower character from a to z
        boolean eow = false; // endOfWord

        Node() {
            for(int i=0;i<26;i++) {
                children[i] = null;
            }
        }
    }

    public static Node root = new Node(); // bydefault root of trie is always empty 

    static void insert(String word) { // T.C(Length of largest string)
        Node curr = root;
        for(int level=0;level<word.length();level++) {
            int idx = word.charAt(level) - 'a';
            if(curr.children[idx] == null ){
                curr.children[idx] = new Node(); // creating new node if no such node is present
            }

            curr = curr.children[idx]; // checking for curr children
        }  

        curr.eow = true; // we reach end of string 
    } 

    public static boolean search(String key) { // T.C(Length of largest string)
        Node curr = root;
        for(int level=0;level<key.length();level++) {
            int idx = key.charAt(level) - 'a';
            if(curr.children[idx] == null ){ // it means character of key string  is not present in children array
                return false;
            }

            curr = curr.children[idx]; // checking for curr children
        }  

        return curr.eow = true; // we reach end of string 
    }

    public static int countNode(Node root) { //counting no of node
        if(root == null) {
            return 0;
        }

        int count = 0;
        for(int i=0;i<26;i++) {
           if(root.children[i] != null) {
            count += countNode(root.children[i]);
           }
        }
        return count + 1;  // adding itself 
    }

  public static void main(String [] args) {
    String str = "ababa"; // ans = 10
    //suffix -> insert in trie
    for(int i=0;i<str.length();i++) {
        String suffix = str.substring(i);
        insert(suffix);
    }
    System.err.println(countNode(root));
 }    
}
