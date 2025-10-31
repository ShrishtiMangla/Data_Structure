package arrays;
public class  kadanesalgo {
    
    public static int maxSubArray(int[] nums) {
        int max = Integer.MIN_VALUE;
        int currSum = 0 ;
        for(int i=0; i<nums.length ; i++) {
            currSum += nums[i];
            if(currSum<0){
                currSum = 0 ;
            }
            else  if(currSum > max) {
                max = currSum ;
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


