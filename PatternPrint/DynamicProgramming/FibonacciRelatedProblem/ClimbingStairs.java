import java.util.*;
public class ClimbingStairs {
    // aaproach 1 -> Recursion
    // O(2^N)
    public static int countWays(int n) { // same as fib
        if(n==0) {
            return 1;
        }
        if(n<0) {
            return 0;
        }
        return countWays(n-1) + countWays(n-2);
    }

    // approacg 2 -> Memoization
    //O(N)
    public static int countWaysMemo(int n, int[] ways) { // same as fib
        if(n==0) {
            return 1;
        }
        if(n<0) {
            return 0;
        }

        if(ways[n] != -1) { // already calculated
            return ways[n];
        }
        ways[n] = countWaysMemo(n-1, ways) + countWaysMemo(n-2, ways); // storing 
        return ways[n];
    }


    // approach -> 3 tabulation method
    public static int countWayTab(int n) {
        int[] dp = new int[n+1];
        dp[0] = 1;

        for(int i=1;i<=n;i++) {
            if(i == 1) {
                dp[i] = dp[i-1];
            }
             else  {
                dp[i] = dp[i-1] + dp[i-2];
             }  
        }
        return dp[n];
    }
     public static void main(String [] args) {
        int n = 5; // n=3 -> 3 & n=4 -> 5 => 8
        int[] ways = new int[n+1];
        Arrays.fill(ways, -1);
        System.out.println(countWays(n));
        System.out.println(countWaysMemo(n, ways));
        System.out.println(countWayTab(n));
     }    
}
