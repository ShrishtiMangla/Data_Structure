package bitManipulation;

public class SingleNumber2 {
    public static void main(String[] args) {
        int[] nums = {2,2,3,2};
        int one = 0;
        int two = 0;
        for(int i=0 ; i<nums.length ; i++){
            one = (one^nums[i])&(~two);
            two = (two^nums[i])&(~one);

        }
        System.out.println(one);
    }
}
