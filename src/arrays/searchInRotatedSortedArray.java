package arrays;

import java.util.Arrays;

public class searchInRotatedSortedArray {

    public static void main(String[] args) {
        int k = 7;
        int[] nums ={1,2,3,5,6,6,7};
        int n=nums.length;
        int steps = 20 % n;

        int[] arr= new int[steps];
        for(int i=0;i<steps;i++){
            arr[i]=nums[i];
        }
        for(int i=0;i< n-steps;i++){
            nums[i]=nums[i+steps];
        }
        for(int i=0;i<steps;i++){
            nums[n-steps+i]=arr[i];

        }
        System.out.println(Arrays.toString(nums));

        boolean ans = search(nums , k);
        System.out.println(ans);
    }

    private static boolean search(int[] nums, int k) {
        for(int i=0;i<nums.length;i++){
            if(nums[i] == k) return true;
        }
        return false;
    }
}
