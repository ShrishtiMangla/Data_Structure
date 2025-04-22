package arrays;

public class maxSubarray {
    public static int maxSubArray(int[] nums) {
        int max = Integer.MIN_VALUE;
        int currSum = 0 ;
        for(int i=0; i<nums.length ; i++) {
            for(int j=i; j<nums.length ; j++) {
                currSum = 0 ;
                for (int k=i; k<=j; k++) {
                    currSum+= nums[k];
                    if (currSum > max) {
                        max = currSum ;
                    }
                }
            }
        }
        return max ;
    }


    public static void main(String[] args) {
        int[] arr = {1, -2, 6, -1, 3};
        int maxSum = maxSubArray(arr);
        System.out.println("Maximum subarray sum is " + maxSum);
    }
}
