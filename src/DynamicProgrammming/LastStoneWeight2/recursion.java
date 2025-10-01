package DynamicProgrammming.LastStoneWeight2;

public class recursion {
    public static void main(String[] args) {
        int[] nums= {2,7,4,1,8,1};
        int totsum=0;
        int n = 0;
        for(int i: nums) totsum+=i;
        System.out.println(totsum);
        int target = totsum/2;
        int s1= rec(nums,target,n);
        System.out.println(s1);
        int ans= Math.abs((2*s1)-totsum);
        System.out.println(ans);
    }

    private static int rec(int[] nums, int target,int n) {
        if(n>= nums.length || target==0 ){
            return 0;
        }
        int inc = 0;
        if(nums[n]<=target){
            inc= nums[n] + rec(nums,target-nums[n],n+1);
        }
        int exc = rec(nums,target,n+1);
        return Math.max(inc,exc);
    }
}
