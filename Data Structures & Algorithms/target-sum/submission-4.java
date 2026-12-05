class Solution {
    private static int f(int idx, int target, int[] nums,int[][] dp) {
        if(idx == 0) {
            if(target == 0 && nums[0] == 0) return 2;
            if(target == 0 || nums[0] == target) return 1;
            return 0;
        }
        if(dp[idx][target]!=-1) return dp[idx][target];
        int notPick = f(idx - 1, target, nums,dp);

        int pick = 0;
        if(nums[idx] <= target) {
            pick = f(idx - 1, target - nums[idx], nums,dp);
        }

        return dp[idx][target]=pick + notPick;
    }

    public int findTargetSumWays(int[] nums, int target) {
        int sum = 0;
        int n=nums.length;
        for(int num : nums) sum += num;

        if(Math.abs(target) > sum) return 0;
        if((sum - target) % 2 != 0) return 0;
        int[][] dp=new int[n][((sum - target) / 2)+1];
        for(int[] row:dp){
            Arrays.fill(row,-1);
        }
        return f(nums.length - 1, (sum - target) / 2, nums,dp);
    }
}