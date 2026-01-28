public class Array{
  static void reverse_array(int[] arr){
    int first = 0, last = arr.length-1;
    while(first < last){
      // swap
      int temp = arr[last];
      arr[last] = arr[first];
      arr[first] = temp;
      first++;
      last--;
    }
  }
  public static void pairs_array(int[] arr){
    for(int i=0;i<arr.length;i++){
      for(int j=i+1;j<arr.length;j++){
        System.out.print( "(" +arr[i]+","+arr[j] +") ");
      }
      System.out.println();
    }
  }


  static void Subarray(int[] arr){
    for(int i=0;i<arr.length;i++){
      int start = i;
      for(int j =i;j<arr.length;j++){
        int end = j;
        int sum=0;
        for(int k=start;k<=end;k++){ // use for printing
          System.out.print(arr[k]+" ");
          sum +=arr[k];
        }
        System.out.println( "sum is : " +sum);
        System.out.println();
      }
      System.out.println();
    }
  }

   static void maxSubarraySum(int[] arr){
    int maxSum = Integer.MIN_VALUE;
    int currSum = 0;


    for(int i=0;i<arr.length;i++){
      int start = i;
      for(int j =i;j<arr.length;j++){
        int end = j;
        currSum=0;
        for(int k=start;k<=end;k++){ // use for printing
          // subarray sum
          currSum +=arr[k];
        }
        System.out.println(currSum);
        if(maxSum < currSum){
          maxSum = currSum;
        }
       
      }
      
    }
    System.out.println("Max subarray sum is : " + maxSum);
  }

  static void maxSubarraySumOptimize(int[] arr){ //optimize code
    int maxSum = Integer.MIN_VALUE;
    int currSum = 0;
    int[] prefix = new int[arr.length];

    prefix[0] = arr[0];
    //calculating prefix array
    for(int i=1;i<prefix.length;i++){
      prefix[i] = prefix[i-1] + arr[i];
    }


    for(int i=0;i<arr.length;i++){
      int start = i;
      for(int j =i;j<arr.length;j++){
        int end = j;
        currSum= start == 0 ? prefix[end] : prefix[end] - prefix[start-1];
        
        if(maxSum < currSum){
          maxSum = currSum;
        }
       
      }
      
    }
    System.out.println("Max subarray sum is : " + maxSum);
  }

  public static void KadaneAlgorithm(int[] arr){
    int maxSum = Integer.MIN_VALUE;
    int currSum = 0;

    for(int i=0;i<arr.length;i++){
      currSum += arr[i];
      if(currSum < 0){
        currSum = 0; // in kadane algo we simple convert the negative value to  0 and use to find 0 subarray sum
      }
      maxSum= Math.max(maxSum,currSum);
    }
    System.out.println("Max subarray sum is : " + maxSum);
  }
  public static void main(String[] args) {
      int[] arr = {-2,-3,4,-1,-2,1,5,-1};
      //reverse_array(arr);

    //  pairs_array(arr);

    //  Subarray(arr);

    //  maxSubarraySum(arr);
     //maxSubarraySumOptimize(arr);

     KadaneAlgorithm(arr);

      // Output: 8,7,6,5,3,1

      // array  reverse printing

  //     for(int i=0;i<arr.length;i++){
  //       System.out.print(arr[i]+" ");
  //     }
  //     System.out.println();
  }
}