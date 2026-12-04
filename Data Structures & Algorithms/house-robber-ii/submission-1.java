class Solution {
    private static int f(int idx,int[] nums,int[] dp){
        if(idx==0){
            return nums[idx];
        }
        if(idx<0) return 0;
        if(dp[idx]!=-1) return dp[idx];
        int notRob=f(idx-1,nums,dp);
        int rob=nums[idx]+f(idx-2,nums,dp);
        return dp[idx]=Math.max(rob,notRob);
    }
    public int rob(int[] nums) {
        int n=nums.length;
        if(n==1) return nums[0];
        int[] first=new int[n-1];
        int[] last=new int[n-1];
        int[] dp1=new int[n-1];
        int[] dp2=new int[n-1];
        Arrays.fill(dp1,-1);
        Arrays.fill(dp2,-1);
        for(int i=0;i<n-1;i++) first[i]=nums[i];
        for(int i=1;i<n;i++) last[i-1]=nums[i];
        return Math.max(f(n-2,first,dp1),f(n-2,last,dp2));
    }
}
