public class Transpose{
  static void printMatrix(int[][] nums){
    int n=nums.length;
    int m=nums[0].length;
    for(int i=0;i<n;i++){
      for(int j=0;j<m;j++){
        System.out.print(nums[i][j] +" ");
      }
      System.out.println();
    }
  }
  static void transpose(int[][] nums){
    int n=nums.length;
    int m=nums[0].length;
    int[][] trans = new int[m][n];
    for(int i=0;i<m;i++){
      for(int j=0;j<n;j++){
           System.out.print(nums[j][i] +" ");
      }
      System.out.println();
    }
  }
  public static void main(String[] args){
    int[][] nums = {
      {1, 2, 3, 11},
      {4, 5, 6, 12},
      {7, 8, 9, 13}
    };

    // Print original matrix
    System.out.println("Original Matrix:");
    printMatrix(nums);
    System.out.println("Transpose Matrix:");
    transpose(nums);

  }
}