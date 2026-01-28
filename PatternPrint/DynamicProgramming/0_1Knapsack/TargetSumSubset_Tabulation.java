 public class TargetSumSubset_Tabulation{
    // O(n * targetSum)
    public static boolean targetSumSubset(int [] arr, int targetSum) {
        int n = arr.length;
        boolean [][] dp = new boolean[n+1][targetSum+1];
        // initialization 
        // i = items & j = sum
        for(int i=0; i<n+1; i++) {
            dp[i][0] = true; // putting true in 0th col & putting false in ith row but it is false by default so no need to initialize explicitly
        }

        for(int i=1; i<n+1; i++) {
            for(int j=1; j<targetSum + 1; j++) {
                int v = arr[i-1];
                // include
                if(v <= j && dp[i-1][j-v] == true) {
                    dp[i][j] = true;
                }
                // exclude
                else if(dp[i-1][j] == true) {
                    dp[i][j] = true;
                }
            }
        }

        print(dp); 
        return dp[n][targetSum];
    }

    public static void print(boolean dp [][]) {
        for(int i=0;i<dp.length;i++) {
            for(int j=0;j<dp[0].length;j++) {
                System.out.print(dp[i][j]+ " ");
            }
            System.out.println();
        }
        System.out.println();
    }
    public static void main(String [] args) {
        int[] arr = {4, 2, 7, 1, 3};
        int targetSum = 10;
        System.out.println(targetSumSubset(arr,targetSum));
    }
}
