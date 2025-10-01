package DynamicProgrammming;

//( str x + str y) - lcs === answer string

public class shortestSuperstring_VVIMP {

    public static void main(String[] args) {
        String x = "bcdf";
        String y= "acdf";
        int m = x.length();
        int n= y.length();
        int[][] dp = new int[m+1][n+1];

        for(int i=1;i<m;i++){
            for(int j=1;j<n;j++){
                if(x.charAt(i)==y.charAt(j)){

                    dp[i][j]= 1+ dp[i-1][j-1];

                }else{
                    dp[i][j]= Math.max(dp[i][j-1],dp[i-1][j]);
                }
            }
        }

        /// THIS IS IMP UNDERSTAND THIS PROPERLY [VV IMP]
        StringBuilder sb = new StringBuilder();
        int i = m, j = n;
        while (i > 0 && j > 0) {
            if (x.charAt(i-1) == y.charAt(j-1)) {
                sb.append(x.charAt(i-1));
                i--; j--;
            } else if (dp[i-1][j] >= dp[i][j-1]) {
                sb.append(x.charAt(i-1));
                i--;
            } else {
                sb.append(y.charAt(j-1));
                j--;
            }
        }

        // Append leftovers
        while (i > 0) sb.append(x.charAt(--i));
        while (j > 0) sb.append(y.charAt(--j));

        System.out.println( sb.reverse().toString());

    }
}
