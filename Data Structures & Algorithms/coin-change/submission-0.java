class Solution {
    private int f(int idx,int amount,int[] coins){
        if(idx==0){
            if(amount%coins[idx]==0)return amount/coins[idx];
            return (int)1e9;
        }
        int notTook=f(idx-1,amount,coins);
        int took=(int)1e9;
        if(amount>=coins[idx]) took=1+f(idx,amount-coins[idx],coins);
        return Math.min(took,notTook);
    }
    public int coinChange(int[] coins, int amount) {
        int n=coins.length;
        int ans=f(n-1,amount,coins);
        return ans>=(int)1e9?-1:ans;
    }
}
