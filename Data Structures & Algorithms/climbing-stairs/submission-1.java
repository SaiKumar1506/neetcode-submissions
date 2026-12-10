class Solution {
    private int f(int idx,int[] dp){
        if(idx==0){
            return 1; 
        }
        if(idx<0) return 0;
        if(dp[idx]!=-1) return dp[idx];
        int left=f(idx-1,dp);
        int right=f(idx-2,dp);
        return dp[idx]=left+right;
    }
    public int climbStairs(int n) {
        int[] dp=new int[n+1];
        // Arrays.fill(dp,-1);
        // return f(n,dp);
        dp[0]=1;
        for(int idx=1;idx<=n;idx++){
            int left=dp[idx-1];
            int right=0;
            if(idx>=2) right=dp[idx-2];
            dp[idx]=left+right;
        }
        return dp[n];
    }
}
