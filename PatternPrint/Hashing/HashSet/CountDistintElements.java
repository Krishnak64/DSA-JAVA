import java.util.*;
// Done BY ME
public class CountDistintElements {
    public static void main(String [] args) {
        int [] nums = {4, 3, 2, 5, 6, 7, 3, 4, 2, 1};

        HashSet<Integer> set = new HashSet<>();
        //adding nums elements in hashset
        for(int i=0;i<nums.length;i++) {
            set.add(nums[i]);
        }

        // printing by loop 

        // int count = 0;

        // // traversing set

        // for(Integer i : set) {
        //     count++;
        // } 
        // System.err.println("Distint no of elements in nums : "+count);
        
        // direct printing
        System.err.println("Distint no of elements in nums : "+set.size());

    }
}
