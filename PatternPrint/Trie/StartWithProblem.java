public class StartWithProblem {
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

    // similar to search function
    public static boolean startWith(String prefix) { // T.C(Length of prefix string)
        Node curr = root;
        for(int level=0;level<prefix.length();level++) {
            int idx = prefix.charAt(level) - 'a';
            if(curr.children[idx] == null ){ // it means character of key string  is not present in children array
                return false;
            }

            curr = curr.children[idx]; // checking for curr children
        }  

        return true; // we reach the prefix last point
    }

  public static void main(String [] args) {
    String [] words = {"apple","app","mango","man","woman"};
    String prefix1 = "app";
    String prefix2 = "moon";
    // insertion 
    for(int i=0;i<words.length;i++) {
        insert(words[i]);
    } 
    System.err.println(startWith(prefix2));
   
 }    
}
