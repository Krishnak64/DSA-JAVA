public class lcsByMemoization {
    // lcs by memoization
    // t.c -> O(n*m)
    public static int lcsByMemo(String str1, String str2, int n, int m , int dp[][]) {
        if(n == 0 || m == 0) {
            return 0;
        }

        if(dp[n][m] != -1) {
            return dp[n][m];  
        }

        if(str1.charAt(n-1) == str2.charAt(m-1)) { // same character
            return dp[n][m] = lcsByMemo(str1, str2, n-1, m-1, dp) + 1; // decreasing length of both string and also storing
        } else { // different length
            int ans1 = lcsByMemo(str1, str2, n-1, m, dp); // decreasing length of str1 and storing 
            int ans2 = lcsByMemo(str1, str2, n, m-1, dp); // decreasing length of str2 and storing 
            return dp[n][m] =  Math.max(ans1, ans2);
        }
    }
    public static void main(String[] args) {
        String str1 = "abcdge";
        String str2 = "abedg";

        int n = str1.length();
        int m = str2.length();
        int dp[][] = new int[n+1][m+1];

        // initialization with -1
        for(int i=0;i<n+1;i++) {
            for(int j=0;j<m+1;j++) {
                dp[i][j] = -1;
            }
        }

        System.out.println(lcsByMemo(str1, str2, n, m, dp));
    }
}
