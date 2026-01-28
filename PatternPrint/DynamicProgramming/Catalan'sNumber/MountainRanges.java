public class MountainRanges {
    // o(n^2)
    public static int mountainRangesTab(int n){
        int dp[]= new int[n+1];

        // initialize
        dp[0]=1;
        dp[1]=1;

        for(int i=2;i<n+1;i++) { // ci
            // i pairs ke liye mountain ranges catalan no ke equal hoga 
            for(int j=0;j<i;j++){
                // ci = cj*ci-j -1;
                int inside = dp[j]; 
                int outside = dp[i-j-1];

                dp[i] += inside*outside;
            }
        }

        // n pairs
        return dp[n];
    }
   public static void main(String[] args) {
        int n=4; // ans 14

        System.out.println(mountainRangesTab(n));
    }
}
