package DynamicProgrammming.LCS;

// find total number of lcs

import java.util.Arrays;

public class Memoization {
    public static int LongCommSubseq(String x, String y ,int m , int n ,int[][] dp){

        //base case
        if(n==0|| m==0){
            return 0;
        }

        if(dp[m][n] != -1) return dp[m][n];

        if (x.charAt(m - 1) == y.charAt(n - 1)) {
            return dp[m][n]= LongCommSubseq(x, y, m - 1, n - 1 , dp) + 1;
        } else {
            int s1 = LongCommSubseq(x, y, m - 1, n,dp);
            int s2 = LongCommSubseq(x, y, m, n - 1,dp);
            return dp[m][n]= (s1 > s2) ? s1 : s2;  /// can also use Math.max()
        }

    }
    public static void main(String[] args) {
        String x = "abcgfjlm";
        String y= "abcdemr";
        int m = x.length();
        int n= y.length();

        int[][] dp = new int[m+1][n+1];
        for (int i = 0; i <=m; i++) {
            Arrays.fill(dp[i], -1);   // row ke saare elements = 1
        }
        int ans = LongCommSubseq(x, y, m, n, dp);
        System.out.println("LCS length: " + ans);

        // dp table print karna
        System.out.println("\nDP Table:");
        for (int i = 0; i <= m; i++) {
            for (int j = 0; j <= n; j++) {
                System.out.printf("%3d ", dp[i][j]);  // formatted print
            }
            System.out.println();
        }
    }
}
