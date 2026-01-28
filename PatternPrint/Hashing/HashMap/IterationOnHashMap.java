import java.util.*;
public class IterationOnHashMap {
    
   public static void main(String[] args) {
       HashMap<String,Integer> hm = new HashMap<>();
        // insert --O(1)
        hm.put("India",100);
        hm.put("China", 150);
        hm.put("Bhutan", 1);
        hm.put("Indonesia", 15);
        hm.put("Nepal", 4);

        //Iteration -- approach 1
        Set<String> keys = hm.keySet(); // keySet return a set of key only
        System.out.println(keys); // print the set of key only 

        
        // for each loop on keys set
        for (String k : keys) {
            System.out.println("key = "+k+ ", value = "+hm.get(k));
        }  

        // Approach 2 - printing key value pair simultaneously
        Set<Map.Entry<String, Integer>> entrySet = hm.entrySet();
        System.out.println(entrySet);
        
   }
}
