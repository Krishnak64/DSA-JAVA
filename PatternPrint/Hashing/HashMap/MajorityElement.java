
import java.util.*;

// done by me
public class MajorityElement {
    public static void main(String[] args) {
        int [] nums ={1,3, 2, 5, 1, 3, 1, 5, 1};

        HashMap<Integer, Integer> hm = new HashMap<>();
        
        for(int i=0; i<nums.length; i++) {
            if(hm.containsKey(nums[i])) {
               hm.put(nums[i],hm.get(nums[i]) + 1);
            }
            else {
                hm.put(nums[i], 1);
            }

           // we can use this line :  hm.put(nums[i], hm.getOrDefault(nums[i], 0) + 1); in  place of above 4 lines
        }

        int max = Integer.MIN_VALUE;
        int majorityElement = -1;

        for (Map.Entry<Integer, Integer> entry : hm.entrySet()) {
            if (entry.getValue() > max) {
                max = entry.getValue();
                majorityElement = entry.getKey();
            }
        }

        System.out.println("Max frequency = " + max);
        System.out.println("Majority Element = " + majorityElement);

    }
}
