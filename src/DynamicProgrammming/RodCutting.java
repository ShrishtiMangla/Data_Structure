package DynamicProgrammming;

public class RodCutting {
    public static void main(String[] args) {
        int [] peice ={1,2,3,4};
        int[] val = {5,6,8,10};
        int[][]dp =new int[peice.length+1][val.length+1];
        System.out.println(maxprofit(peice, val,dp));
    }
// isme dp[i][j] ka matlab h ki hume j length ki rod ko i pieces m kaatna h to max profit kya hoga usme
    private static int maxprofit(int[] piece, int[] val, int[][] dp) {
        //matrix ka first row aur column dono zero honge jo pehele se hi initialize kra hota h
        for(int i = 1; i<= piece.length ; i++){
            for(int j = 1; j<= piece.length; j++){
                if(j >=i){
                    dp[i][j]= Math.max(val[i-1] + dp[i][j-1] , dp[i-1][j]);
                }else{
                    dp[i][j]=dp[i-1][j];
                }
            }
        }
        return dp[piece.length][val.length];
    }
}
