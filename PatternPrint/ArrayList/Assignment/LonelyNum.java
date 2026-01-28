import java.util.*;

public class LonelyNum{
  //First Approach
  public static ArrayList lonelyNum(ArrayList<Integer> nums){
    Collections.sort(nums);
    ArrayList<Integer> list = new ArrayList<>();
     for(int i=1;i<nums.size()-1;i++){
       if(nums.get(i-1)+1 < nums.get(i) && nums.get(i)+1 < nums.get(i+1)){

        list.add(nums.get(i));
       }
     }

     if(nums.size() == 1){
      list.add(nums.get(0));
     }

     if(nums.size()>1){
      if(nums.get(0)+1 < nums.get(1)){
          list.add(nums.get(0));
      }
      if(nums.get(nums.size()-2) + 1 < nums.get(nums.size()-1)){
        list.add(nums.get(nums.size()-1));
      }
     }
     return list;
  }

  //second Approach

  public static List<Integer> findLonely(int[] nums) {
        List<Integer> ans = new ArrayList<>();
        int n = nums.length;

        Arrays.sort(nums);

        for(int i=0;i<nums.length;i++){

            if((i==0 || nums[i] - nums[i-1] > 1)  && (i==n-1 || nums[i+1] - nums[i] > 1)) {
                ans.add(nums[i]);
            }
        }
        return ans;
    }
  public static void main(String[] args) {
      int[] nums = {1, 3, 5, 3};
      System.out.println(findLonely(nums));


      ArrayList<Integer> list = new ArrayList<>();
      list.add(1);
      list.add(3);
      list.add(5);
      list.add(3);
      System.out.println(lonelyNum(list));
  }
}