class Solution {
    public static boolean ans(int[] nums,int target){
        int n=nums.length;
        boolean[][] dp=new boolean[n][target+1];
        for(int j=0;j<=target;j++){
            dp[0][j]=(j==nums[0]);
        }
        for(int idx=1;idx<n;idx++){
            for(int tar=0;tar<=target;tar++){
                boolean notPick=dp[idx-1][tar];
                boolean pick=false;
                if(nums[idx]<=tar) pick=dp[idx-1][tar-nums[idx]];
                dp[idx][tar]=pick||notPick;
            }
        }
        return dp[n-1][target];
    }
    public boolean canPartition(int[] nums) {
        int n=nums.length;
        int sum=0;
        for(int i=0;i<n;i++) sum+=nums[i];
        
        if(sum%2!=0) return false;

        
        if(ans(nums,sum/2)){
            return true;
        }
        return false;
    }
}
