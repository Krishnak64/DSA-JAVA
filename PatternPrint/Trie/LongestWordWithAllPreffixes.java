public class LongestWordWithAllPreffixes {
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

    public static String ans = "";

    public static void longestWord(Node root, StringBuilder temp) {
        if(root == null) {
             return;
        }

        for(int i=0;i<26;i++) {
            if(root.children[i] != null && root.children[i].eow == true) {
                char ch = (char)(i+'a');
                temp.append(ch);
                if(temp.length() > ans.length()) {
                    ans = temp.toString();
                }
                longestWord(root.children[i], temp);
                temp.deleteCharAt(temp.length()-1); // backtacking
            }
        }
    }

  public static void main(String [] args) {
    String [] words = {"a","banana","app","appl","ap","apply","apple"};
    // insertion 
    for(int i=0;i<words.length;i++) {
        insert(words[i]);
    }
    longestWord(root, new StringBuilder(""));
    
    System.out.println(ans);
 }    
}
