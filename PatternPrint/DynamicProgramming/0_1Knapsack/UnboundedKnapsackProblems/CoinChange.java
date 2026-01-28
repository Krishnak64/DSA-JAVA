package UnboundedKnapsackProblems;

public class CoinChange {
    public static int coinChange(int coin[] , int sum) {
        int n = coin.length;
        int dp[][] = new int[n+1][sum+1];
        
        // initialize - sum is 0
        // i -> coins, j -> sum/change
        for(int i=0;i<n+1;i++) {
            dp[i][0] = 1;
        }

        for(int j=1;j<sum+1;j++) {
            dp[0][j] = 0;
        }

        // O(n*sum)
        for(int i=1;i<n+1;i++) {
            for(int j=1;j<sum+1;j++) {
                if(coin[i-1] <= j) { // valid condition
                    dp[i][j] = dp[i][j-coin[i-1]] + dp[i-1][j]; // include + exclude
                } else { // invalid condition
                    dp[i][j] = dp[i-1][j];
                }
            }
        }
        return dp[n][sum];
    }
    public static void main(String [] args) {
        int coin[] = {2, 5, 3, 6};
        int sum = 10; // ans = 5;

        System.out.println(coinChange(coin, sum));
    }
}
