package DynamicProgrammming.jumpGame;

public class byRecursion {
    public static boolean fibo(int idx, int[] nums) {
        if (idx == nums.length - 1) return true;


        for(int i=1;i<=nums[idx];i++){
            if(idx+i<nums.length ) {
                if (fibo(idx + i, nums)) {  // fix: check sab jumps
                    return true;
                }
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int[] nums = {3,2,1,0,4};
        int n = nums.length;
        int idx = 0;
        System.out.println(fibo(idx, nums));

    }
}
