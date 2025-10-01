package DynamicProgrammming.TargetSum;

import java.util.Arrays;

public class By_memoization {
    public static int recursion(int[] nums, int n, int target, int[][] dp) {
        // base cases
        if (target == 0) return 1;       // subset ban gaya
        if (n == 0) return 0;            // elements khatam ho gaye

        // already solved?
        if (dp[n][target] != -1) return dp[n][target];

        // don't take current element
        int notTake = recursion(nums, n - 1, target, dp);

        // take current element if it is <= target
        int take = 0;
        if (nums[n - 1] <= target) {
            take = recursion(nums, n - 1, target - nums[n - 1], dp);
        }

        return dp[n][target] = take + notTake;
    }

    public static void main(String[] args) {
        int[] nums = {1, 1, 1, 1, 1};
        int k = 3;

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
        for (int[] row : dp) Arrays.fill(row, -1);

        int ways = recursion(nums, n, target, dp);
        System.out.println("Number of ways: " + ways); // ✅ Output: 5
    }
}
