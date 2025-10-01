package DynamicProgrammming;

public class longestCommSubstring {
    public static void main(String[] args) {
        String x = "bcdf";
        String y= "acdf";
        int m = x.length();
        int n= y.length();
        int[][] dp = new int[m+1][n+1];
        int ans = 0;
        for (int i = 1; i <=m; i++) {
            for (int j = 1; j <=n; j++) {//valid
                if (x.charAt(i - 1) == y.charAt(j - 1)) {
                    dp[i][j]= 1+dp[i-1][j-1]  ;
                    ans = Math.max(dp[i][j] , ans);
                } else { // invalid
                    dp[i][j]= 0;
                }
            }
        }

        for (int i = 0; i <= m; i++) {
            for (int j = 0; j <= n; j++) {
                System.out.printf("%3d ", dp[i][j]);  // formatted print
            }
            System.out.println();
        }
        System.out.println( ans);
    }
}
