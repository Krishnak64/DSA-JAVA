public class KadaneAlgorithm{
  public static void KadaneAlgorithm(int[] arr){
    int maxSum = Integer.MIN_VALUE;
    int currSum = 0;

    for(int i=0;i<arr.length;i++){
      currSum += arr[i];
      if(currSum < 0){
        currSum = 0; // in kadane algo we simple convert the negative value to  0 and use to find subarray sum
      }
      maxSum= Math.max(maxSum,currSum);
    }
    System.out.println("Max subarray sum is : " + maxSum);
  }
  public static void main(String[] args) {
    int[] arr = {-2,1,-3,4,-1,2,1,-5,4};
    KadaneAlgorithm(arr);
  }
}