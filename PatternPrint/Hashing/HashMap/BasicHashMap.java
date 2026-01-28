
import java.util.HashMap;

public class BasicHashMap {
    // hashmap in java is unorder map
    public static void main(String [] args) {
        //create
        HashMap<String,Integer> hm = new HashMap<>();
        // insert --O(1)
        hm.put("India",100);
        hm.put("China", 150);
        hm.put("Bhutan", 1);

        System.out.println(hm);
        // Get -- it is use to get the value from key -- O(1)
        int population = hm.get("India");
        System.out.println(population);

        // ContainsKey - return boolean value -- O(1)
        System.out.println(hm.containsKey("India")); // true
        System.out.println(hm.containsKey("Indonesia")); // false

        // remove -- delete key and return  value
        System.out.println(hm.remove("China"));
        System.out.println(hm);

        // size
        System.out.println(" size of hm is " + hm.size());

        // isEmpty
        System.out.println(hm.isEmpty());

        // clear
        hm.clear();
        System.err.println(hm.isEmpty());

    }
}
