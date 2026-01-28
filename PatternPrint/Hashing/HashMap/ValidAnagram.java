import java.util.*;

// Done by me

public class ValidAnagram {
    public static boolean isAnagram(String s, String s2) {
        int n = s.length();
        int n2 = s2.length();

        if(n != n2) {
            return false;
        }
        HashMap<Character,Integer> h1 = new HashMap<>();
        HashMap<Character,Integer> h2 = new HashMap<>();

        // for string s
        for(int i=0;i<s.length();i++) {
            char ch = s.charAt(i);
            if(h1.containsKey(ch)) { // storing  fequency of each character
                h1.put(ch, h1.get(ch) + 1);
            } else {
                h1.put(ch, 1);
            }
        }

        //  for string s2
        for(int i=0; i<s2.length(); i++) {
            char ch = s2.charAt(i);
            if(h2.containsKey(ch)) {
                h2.put(ch, h2.get(ch) + 1);  
            } else {
                h2.put(ch, 1);
            }
        }


        Set<Character> keys = h1.keySet();
        
        for (Character c : keys) {
            if(!(h1.containsKey(c) == h2.containsKey(c))) {
                return false;
            }
        }
        
        return true;
    }

    // by maa'm

    public static boolean isAnagram2(String s, String t) {
        int n = s.length();
        int n2 = t.length();

        if(n != n2) {
            return false;
        }


         

        for(int i=0;i<t.length();i++) {
            char ch = t.charAt(i);
            if(map.get(ch) != null) {
                if(map.get(ch) == 1) {
                    map.remove(ch);
                } else {
                    map.put(ch, map.get(ch) - 1);
                }
            } else {
                return false;
            }
        }
        return map.isEmpty();
    }
    public static void main(String [] args) {
        String s = "earth"; // O(n)
        String s2 = "heart";

        System.out.println(isAnagram(s, s2));

        System.out.println(isAnagram2(s, s2));

    }
}
