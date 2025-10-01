package DynamicProgrammming.LastStoneWeight2;

public class tabulation {
    public static void main(String[] args) {
        int[] nums= {31,26,33,21,40};
        int totsum=0;

        int n = 0;
        int len= nums.length;

        for(int i: nums) totsum+=i;
        System.out.println(totsum);

        int target = totsum/2;

        int[][] dp = new int[len+1][target+1];

        for(int i=1; i<=len; i++){
            for(int j=1; j<=target; j++) {
                int notTake = dp[i - 1][j];
                int take = 0;
                if (nums[i - 1] <= j) {
                    take = Math.max(dp[i - 1][j], nums[i - 1] + dp[i - 1][j - nums[i - 1]]);
                }
                dp[i][j] = Math.max(take, notTake);
            }
        }

        for(int i=0;i<=len;i++){
            for(int j=0;j<=target; j++){
                System.out.print(dp[i][j]+ " ");
            }
            System.out.println();
        }

        int ans= Math.abs((2*dp[len][target])-totsum);
        System.out.println(ans);
    }
}
