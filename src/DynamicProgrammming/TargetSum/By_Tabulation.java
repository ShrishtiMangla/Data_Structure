package DynamicProgrammming.TargetSum;

//sum[p]+ sum[n]=target
//sum[p]- sum[n]=total sum
//adding these 2 equations => 2 sum[p]= target + total sum
//sum[p] = (target + total sum)/2

// ab ye problem normal subset sum jaisi hogayi jisme target sum[p] h

import java.util.Arrays;

public class By_Tabulation {

        public static void main(String[] args) {
            int[] nums = {1};
            int k = 0;

            int totsum = 0;
            for (int x : nums) totsum += x;

            if ((k + totsum) % 2 != 0) {
                System.out.println("No solution");
                return;
            }

            int target = (k + totsum) / 2;
            int n = nums.length;

            // dp initialization
            int[][] dp = new int[n + 1][target + 1];


            for(int i=0 ; i<=n ; i++){ //initialization

                dp[i][0]=1;

            }

            for (int i = 1; i <= n; i++) {
                for (int j = 1; j <= target; j++) {
                    int inc = 0;
                    if (j >= nums[i - 1]) {
                        inc = dp[i - 1][j - nums[i - 1]];
                    }
                    int exc = dp[i - 1][j];
                    dp[i][j] = inc + exc;
                }
            }

            System.out.println("Number of ways: " + dp[n][target]); // ✅ Output: 5
        }


}
