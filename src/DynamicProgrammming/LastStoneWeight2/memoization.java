package DynamicProgrammming.LastStoneWeight2;

public class memoization {
    public static void main(String[] args) {
        int[] nums= {2,7,4,1,8,1};
        int totsum=0;

        int n = 0;
        int len= nums.length;

        for(int i: nums) totsum+=i;
        System.out.println(totsum);

        int target = totsum/2;

        int[][] dp = new int[len+1][target+1];

        int s1= memo(nums,target,n,dp);
        System.out.println(s1);

        int ans= Math.abs((2*s1)-totsum);
        System.out.println(ans);
    }

    private static int memo(int[] nums, int target,int n , int[][] dp) {
        if(n>= nums.length || target==0 ){
            return 0;
        }
        //initialization

        if(dp[n][target]!=0){
            return dp[n][target];
        }
        else {
            int inc = 0;
            if (nums[n] <= target) {
                inc = nums[n] + memo(nums, target - nums[n], n + 1, dp);
            }
            int exc = memo(nums, target, n + 1, dp);

            return Math.max(inc, exc);
        }
    }
}
