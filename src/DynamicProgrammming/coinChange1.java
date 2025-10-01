package DynamicProgrammming;

public class coinChange1 {
    public static int coinChange(int[] coins, int amount,  int[][] dp) {
        //initialization
        for(int i=0;i<=amount ; i++){
            dp[0][i]= Integer.MAX_VALUE -1;
        }

        // ye sirf first row k liye
        for(int i=1 ,  j=1 ; j<=amount ;j++){
            if(j % coins[i-1] ==0){
                dp[i][j] = j / coins[i-1];
            }else{
                dp[i][j]= Integer.MAX_VALUE -1;
            }
        }

        //rest table
        for(int i=2;i<= coins.length ; i++){
            for(int j=1;j<=amount;j++){
                if(coins[i-1] <=j){
                    dp[i][j]= Math.min(1+dp[i][j-coins[i-1]] , dp[i-1][j]);
                }else{
                    dp[i][j]=dp[i-1][j];
                }
            }
        }
        return dp[coins.length][amount];
    }
    public static void main(String[] args) {
        int[] nums = {1,2,5};
        int n=nums.length;
        int sum=11;
        int[][] dp = new int[n+1][sum+1];
        System.out.println(coinChange(nums, sum , dp));
    }
}
