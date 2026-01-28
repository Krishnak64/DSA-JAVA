import java.util.*;
public class FindItineraryForTickets {
    public static String getStart(HashMap<String, String> tickets) {
        HashMap<String, String> revMap = new HashMap<>(); // it contains key as value and value as a key

        for(String key : tickets.keySet()) {
            revMap.put(tickets.get(key), key);
        }
 
        for(String key : tickets.keySet()){
            if(!revMap.containsKey(key)) {
                return key; // starting point
            }
        }

        return null;
    }
    public static void main(String [] args) {
        HashMap<String, String> tickets = new HashMap<>(); // given 
        tickets.put("Chennai","Bengaluru");
        tickets.put("Mumbai","Delhi");
        tickets.put("Goa","Chennai");
        tickets.put("Delhi","Goa");

        String start = getStart(tickets);
        System.err.print(start);
        for(String key : tickets.keySet()) {
            System.err.print(" -> " +tickets.get(start));
            start = tickets.get(start);
        }
        System.out.println();
    }
}
