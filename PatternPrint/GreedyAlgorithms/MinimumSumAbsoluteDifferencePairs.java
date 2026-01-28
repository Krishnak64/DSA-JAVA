
import java.util.Arrays;

public class MinimumSumAbsoluteDifferencePairs {
  public static void main(String[] args) { // T.C -->O(nlogn) + O(n) = O(nlogn)
      int [] A = {4, 1, 8, 7};
      int [] B = {2, 3, 6, 5};
      int n = A.length;
      int minDiff = 0;
      // Sort both arrays
      Arrays.sort(A);
      Arrays.sort(B);
      int i=0;
      int j=0;
      while(i<n && j<n) {
        minDiff = minDiff +  Math.abs(A[i] - B[j]);
        i++;
        j++;
      }
      System.out.println("Absolute Minimum sum : " + minDiff);
  }
}