public class WordBreakProblem {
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

    public static boolean wordBreak(String key) {
        if(key.length()==0) {
            return true;
        }
        for(int i=1;i<=key.length();i++) {
            if(search(key.substring(0,i)) && wordBreak(key.substring(i))) {
                return true;
            } 
        }

        return false;
    }

  public static void main(String [] args) {
    String [] words = {"i", "like", "sam", "samsung", "mobile", "ice" }; // given
    for(int i=0;i<words.length;i++) {
        insert(words[i]);
    }
    
    String key  = "ilikesamsung"; // given

    System.out.println(wordBreak(key));
 }    
}
