public class LcsByRecursion {
    public static int lcs(String str1, String str2, int n, int m) {
        if(n == 0 || m == 0) {
            return 0;
        }

        if(str1.charAt(n-1) == str2.charAt(m-1)) { // same character
            return lcs(str1, str2, n-1, m-1) + 1; // decreasing length of both string
        } else { // different length
            int ans1 = lcs(str1, str2, n-1, m); // decreasing length of str1
            int ans2 = lcs(str1, str2, n, m-1); // dereasing length of str2
            return Math.max(ans1, ans2);
        }
    }
    public static void main(String[] args) {
        String str1 = "abcdge";
        String str2 = "abedg";

        System.err.println(lcs(str1, str2, str1.length(), str2.length()));

    }
}
  