public class sumOfNoInSecondRow{
  //QUESTION --- 2
  static int SumOfSecondRow(int[][] nums){
    int sum = 0;
    for(int i=1;i<=1;i++){
      for(int j=0;j<nums[0].length;j++){
        sum += nums[i][j];
      }
    }
    return sum;
  }
  public static void main(String[] args) {
      int[][] nums = {{1,4,9},
                      {11,9,3},
                      {7,2,3}};
      System.out.println(SumOfSecondRow(nums)); // Output: 23
      // Explanation: The second row is {11, 9, 3}, and the sum is 11 + 9 + 3 = 23.
  }
}