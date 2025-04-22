package arrays;
public class prefixSum {
   
    public static int maxprefixArray(int[] nums) {
        int max = Integer.MIN_VALUE;
        int currSum = 0 ;
        int []prefix = new int[nums.length];
        prefix[0] = nums[0];
        for (int k=1;k<nums.length ; k++){
            prefix[k]=prefix[k-1]+nums[k];
        }
        for(int i=0; i<nums.length ; i++) {
            for(int j=i; j<nums.length ; j++) {
                currSum = i==0 ? prefix[j]:prefix[j]-prefix[i-1] ;
                
                    if (currSum > max) {
                        max = currSum ;
                    }
                
            }
        }
        return max ;
    }


    public static void main(String[] args) {
        int[] arr = {1, -2, 6, -1, 3};
        int maxSum = maxprefixArray(arr);
        System.out.println("Maximum subarray sum is " + maxSum);
    }
}


