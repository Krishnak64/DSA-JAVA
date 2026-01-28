public class TribonacciNumber {

    public static void print(int f[]) {
        for(int i=0;i<f.length;i++) {
            System.out.print(f[i] + " ");
        }
        System.err.println();
    }
    public static int tribo_No(int n, int[] f) {
        // Custom base cases: 0, 0, 1
        if (n == 0 || n == 1) return 0;
        if (n == 2) return 1;

        if (f[n] != 0) return f[n];

        f[n] = tribo_No(n - 1, f) + tribo_No(n - 2, f) + tribo_No(n - 3, f);
        return f[n];
    }

    // tabular approach

    public static void printTrib(int n) {
        int dp[] = new int[n];
        dp[0] = dp[1] = 0;
        dp[2] = 1;

        for(int i=3;i<dp.length;i++) {
            dp[i] = dp[i-1] + dp[i-2] + dp[i-3];
        }
        for(int i=0;i<dp.length;i++) {
            System.out.print(dp[i]+ " ");
        }
    }
    public static void main(String [] args) {
        int n = 5;

        int f[] = new int[n+1];

        tribo_No(n,f);
        print(f);

        printTrib(n);
    }
}
