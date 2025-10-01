package DynamicProgrammming.TargetSum;

public class By_recursion {
    public static int recursion(int[] nums, int n, int target, int currsum) {
        // base case: jab saare elements cover ho gaye
        if (n == nums.length) {
            return (currsum == target) ? 1 : 0;
        }

        // choice 1: include nums[n]
        int include = recursion(nums, n + 1, target, currsum + nums[n]);

        // choice 2: exclude nums[n]
        int exclude = recursion(nums, n + 1, target, currsum);

        return include + exclude;
    }

    public static void main(String[] args) {
        int[] nums = {1, 1, 1, 1, 1};
        int k = 3;

        // total sum
        int totsum = 0;
        for (int x : nums) totsum += x;

        // check valid
        if ((k + totsum) % 2 != 0) {
            System.out.println("No solution");
            return;
        }

        int target = (k + totsum) / 2;

        int ways = recursion(nums, 0, target, 0);
        System.out.println(ways); // ✅ Output: 5
    }
}
