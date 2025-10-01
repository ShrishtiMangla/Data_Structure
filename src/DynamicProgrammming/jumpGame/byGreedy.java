package DynamicProgrammming.jumpGame;

// is ques m optimised kuch nhi pucha to hum greedy bhi laga sakte h

public class byGreedy {
    public static void main(String[] args) {
        int[] nums = {3,2,1,1,4};
        int n = nums.length;
        int idx = 0;
        System.out.println(greed(idx, nums));

    }

    private static boolean greed(int idx, int[] nums) {
        int finalpos = nums.length -1;
        for(int i=nums.length -2 ; i>=0 ;i-- ){
            if(i+nums[i]>= finalpos){
                finalpos= idx;
            }
        }
        return finalpos==0;
    }
}
