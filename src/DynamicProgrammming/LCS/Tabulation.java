package DynamicProgrammming.LCS;

import java.util.Arrays;

public class Tabulation {
    public static void main(String[] args) {
        String x = "bcgf";
        String y= "afdc";
        int m = x.length();
        int n= y.length();
        int[][] dp = new int[m+1][n+1];
        for (int i = 1; i <=m; i++) {
            for (int j = 1; j <=n; j++) {//valid
                if (x.charAt(i - 1) == y.charAt(j - 1)) {
                    dp[i][j]= 1+dp[i-1][j-1]  ;
                } else { // invalid
                    dp[i][j]= Math.max(dp[i-1][j] , dp[i][j-1]);
                }
            }
        }

        for (int i = 0; i <= m; i++) {
            for (int j = 0; j <= n; j++) {
                System.out.printf("%3d ", dp[i][j]);  // formatted print
            }
            System.out.println();
        }
        System.out.println( dp[m][n] );
    }
}
