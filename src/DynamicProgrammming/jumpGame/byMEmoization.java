package DynamicProgrammming.jumpGame;
import java.util.*;

public class byMEmoization {
    public static boolean memo(int idx, int[] nums, int[] dp) {
        if (idx == nums.length - 1) return true;
        if(dp[idx]!= -1) return dp[idx]==1; //Agar dp[idx] ki value 1 hai → return true.

        for(int i=1;i<=nums[idx];i++){
            if(idx+i<nums.length ) {
                if (memo(idx + i, nums,dp)) {  // fix: check sab jumps
                    dp[idx] = 1;
                    return true;
                }
            }


        }
        dp[idx]=0;
        return false;
    }

    public static void main(String[] args) {
        int[] nums = {3,2,1,0,4};
        int n = nums.length;
        int idx = 0;
        int[] dp = new int[n+1];
        Arrays.fill(dp,-1);
        System.out.println(memo(idx, nums,dp));

    }
}
