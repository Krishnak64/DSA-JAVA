public class MatrixChainMultiplicationByTab {
    public static int mcmTab(int arr[]) {
        int n = arr.length;
        int dp[][] = new int[n][n];

        // initialization
        for(int i=0; i<n; i++) {
            dp[i][i] = 0; // diagonal initailize
        }

        // bottom-up
        for(int len=2; len<=n-1; len++) { // diagonal
            for(int i=1;i<=n-len;i++) { /// row
                int j = i+len-1; // col

                dp[i][j] = Integer.MAX_VALUE;
                for(int k=i; k<=j-1;k++) { // cut kaha par lagana ha 
                    int cost1 = dp[i][k];
                    int cost2 = dp[k+1][j];
                    int cost3 = arr[i-1] * arr[k] * arr[j];
                    dp[i][j] = Math.min(dp[i][j], cost1 + cost2 + cost3);
                }
            }
        }

        print(dp);
        return dp[1][n-1]; // ans
    }

    public static void print(int dp[][]){
        for(int i=0;i<dp.length;i++) {
            for(int j=0;j<dp.length;j++) {
                System.out.print(dp[i][j] +" ");
            }
            System.err.println("");
        }
        System.out.println();
    }
    public static void main(String [] args) {

        int arr[] = {1, 2, 3, 4 , 3}; // n = 5;
        System.out.println(mcmTab(arr));
    }
}
