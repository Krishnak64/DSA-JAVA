import java.util.HashMap;

public class TwoSum {
    public static int[] twoSum(int[] arr, int target) {
        HashMap<Integer, Integer> hm = new HashMap<>();
        
        for(int i=0;i< arr.length;i++) {
          int diff = target - arr[i];
          if(hm.containsKey(diff)) {
            return new int [] {hm.get(diff), i}; // we do it to mentain order but we can change it
          }
          hm.put(arr[i], i);
        }
        return new int[] {0, 0};
    }
    public static void main(String[] args) {
        int [] arr = {2, 7, 11, 15};
        int target = 9;
 
        int [] ans = twoSum(arr, target);

        for(int i=0;i<ans.length;i++){
            System.err.print(ans[i] +" ");
        }
       
    }
}
