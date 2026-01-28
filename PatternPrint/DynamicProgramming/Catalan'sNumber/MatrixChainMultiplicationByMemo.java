import java.util.*;
public class MatrixChainMultiplicationByMemo {
    public static int mcmByMemo(int arr[], int i, int j, int dp[][]) {
        if(i == j) {
            return 0; // single matrix case
        }

        if(dp[i][j] != -1) {
            return dp[i][j];
        }
        int ans = Integer.MAX_VALUE;
        for(int k=i; k<=j-1; k++) {
            int cost1 = mcmByMemo(arr, i, k, dp); // Ai........Ak  =>  arr[i-1] x arr[k]
            int cost2 = mcmByMemo(arr, k+1, j, dp); // Ai+1......Aj => arr[k] x arr[j]
            int cost3 = arr[i-1]*arr[k]*arr[j];

            int finalCost = cost1 + cost2 + cost3;
            ans = Math.min(ans, finalCost);
        }

        return dp[i][j] = ans; // minCost
    }

      public static void main(String[] args) {
        int arr[] = {1, 2, 3, 4, 3};
        int n = arr.length;

        int dp[][] = new int[n][n];
        for(int i=0;i<n;i++) {
            Arrays.fill(dp[i], -1);
        }

        System.out.println(mcmByMemo(arr, n, n, dp));
    }
}
