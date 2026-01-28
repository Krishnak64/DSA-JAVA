public class MaximumOfAllSubArraysOfSizeK {
  public static int[] maximumSubarrayOfGivenSize(int [] arr , int k) {
    
    int n = arr.length;
    int [] a = new int[n-k+1];
    for(int i=0;i<=n-k;i++) {
      int max = arr[i];
      for(int j=i;j<i+k;j++) {
           if(max < arr[j]) {
            max = arr[j];
           }
      }
        a[i] = max;
    }
    return a;
  }
  public static void main(String[] args) {
      int [] arr = {1,2,3,1,4,5,2,3,6};
      int k = 3;

      int [] result = maximumSubarrayOfGivenSize(arr, k);
      for(int i=0;i<result.length;i++) {
        System.out.print(result[i] + " ");
      }
  }
}