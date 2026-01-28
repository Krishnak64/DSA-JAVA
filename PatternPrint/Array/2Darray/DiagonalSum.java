public class DiagonalSum{
  public static int Diagonal_Sum(int[][] nums){
    int n = nums.length;// for array row no
    int m=nums[0].length; // for col array no
    int sum = 0;
    // primary diagonal_sum
    for(int i=0;i<n;i++){
      for(int j=0;j<m;j++){
          if(i==j){
            sum += nums[i][j];
          }
          else if(i+j == n-1){
            sum += nums[i][j];
          }
      }
    }
    return sum;
    }

    // optimize code
    public static int OptimizeDiagonal_Sum(int[][] nums){
      int n = nums.length;
      int sum = 0;
      for(int i=0;i<n;i++){
        // primary diagonal sum
          sum += nums[i][i];
          // secondary diagonal sum
          if(i !=n -i - 1) sum += nums[i][n-i-1];
      }
      return sum;
    }
  public static void main(String[] args) {
      int[][] nums = {{1,2,3,4},
                      {5,6,7,8},
                      {9,10,11,12},
                      {13,14,15,16}};
      System.out.println(Diagonal_Sum(nums));
      System.out.println(OptimizeDiagonal_Sum(nums));
  }
}