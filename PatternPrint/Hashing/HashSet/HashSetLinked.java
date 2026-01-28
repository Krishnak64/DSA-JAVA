import java.util.*;

public class HashSetLinked {
    public static void main(String [] args) {
        LinkedHashSet<String> cities = new LinkedHashSet<>();
        cities.add("Delhi");
        cities.add("Mumbai");
        cities.add("Noida");
        cities.add("Agra");
        System.out.println(cities);
    }
}
