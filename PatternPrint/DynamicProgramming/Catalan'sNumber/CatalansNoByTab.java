public class CatalansNoByTab {
    // o(n^2)
    public static int catalanTab(int n){
        int dp[]= new int[n+1];

        // initialize
        dp[0]=1;
        dp[1]=1;

        for(int i=2;i<=n;i++) { // ci
            for(int j=0;j<i;j++){
                dp[i] += dp[j]*dp[i-j-1]; // ci = cj*ci-j -1;
            }
        }
        return dp[n];
    }
   public static void main(String[] args) {
        int n=4;

        System.out.println(catalanTab(n));
    }
}
