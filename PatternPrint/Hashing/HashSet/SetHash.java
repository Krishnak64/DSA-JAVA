
import java.util.*;

public class SetHash {
    public static void main(String[] args) {
        HashSet<Integer> set = new HashSet<>();
        set.add(1);
        set.add(3);
        set.add(2);
        set.add(8);
        set.add(1);
        set.add(0);


        System.err.println(set.size());
        
        System.out.println(set);
        set.remove(1);

        if(set.contains(2)) {
            System.err.println("set contains 2");
        }
        set.clear();
        System.out.println(set.isEmpty());
    }
}
