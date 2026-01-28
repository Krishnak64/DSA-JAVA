public class Fibonacci {
    //Memoziration Method - Approach 1
    public static int fib(int n, int [] f) { // arr help us to optimize time complexity from O(2^N) to O(N)
        if(n==1 || n==0) {
            return n;
        }
        if(f[n] != 0) { // fib(n) is already calculated
            return f[n];
        }

        f[n] = fib(n-1, f) + fib(n-2, f);

        return f[n];
    }

    // Tabulation Method - Approach 2
    public static int fibTabulation(int n) {
        int[] dp = new int[n+1]; // 0, 0, 0, 0, 0
        dp[0] = 0;
        dp[1] = 1;
        for(int i=2;i<=n;i++) {
            dp[i] = dp[i-1] + dp[i-2];
        }
        return dp[n]; // ans storing idx
    }
    public static void main(String [] args) {
        int n=5;
        int [] f = new int[n+1]; // 0, 0, 0, 0, 0, 0 (storing fib of each no)
        System.out.println(fib(n, f));
        System.out.println(fibTabulation(n));
    }
} 
