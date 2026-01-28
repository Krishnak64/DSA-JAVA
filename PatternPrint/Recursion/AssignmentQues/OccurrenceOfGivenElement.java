public class OccurrenceOfGivenElement{
  public static void occurrencOfElement(int[] nums,int i,  int key){
    if(i == nums.length){
      return;
    }
     if(nums[i] == key){
      System.out.println(i);
      
     }
     occurrencOfElement(nums, i+1, key);
  }
  public static void main(String[] args) {
      int[] nums = {1,2,3,4,5,2,2,5};
      occurrencOfElement(nums,0,5);
  }
}