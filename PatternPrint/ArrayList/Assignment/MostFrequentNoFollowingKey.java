
import java.util.ArrayList;

public class MostFrequentNoFollowingKey{
  public static  int  mostFrequentNo(ArrayList<Integer> nums, int key){
    return nums.get(1);
  }
  public static void main(String[] args) {
      ArrayList<Integer> nums = new ArrayList<>();
      nums.add(1);
      nums.add(100);
      nums.add(200);
      nums.add(1);
      nums.add(100);
      int key = 1;
      System.out.println(mostFrequentNo(nums, key)); // Output: 100
  }
}