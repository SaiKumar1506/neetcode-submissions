class Solution {
    private int f(int idx,int amount, int[] coins,int[][] dp){
        if(amount==0){
            return 1;
        }
        if(idx==0 && amount%coins[idx]==0){
            return 1;
        }
        if(idx<=0 && amount!=0){
            return 0;
        }
        if(dp[idx][amount]!=-1) return dp[idx][amount];

        int notTake=f(idx-1,amount,coins,dp);
        int take=0;
        if(amount>=coins[idx]) take=f(idx,amount-coins[idx],coins,dp);
        return dp[idx][amount]=take+notTake;
    }
    public int change(int amount, int[] coins) {
        int n=coins.length;
        int[][] dp=new int[n][amount+1];
        for(int[] row:dp){
            Arrays.fill(row,-1);
        }
        return f(n-1,amount,coins,dp);
    }
}