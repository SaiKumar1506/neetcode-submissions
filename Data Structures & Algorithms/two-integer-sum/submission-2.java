class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n=nums.length;
        int[][] res=new int[n][2];
        for(int i=0;i<n;i++){
            res[i][0]=nums[i];
            res[i][1]=i;
        }
        Arrays.sort(res,(a,b)->a[0]-b[0]);
        int i=0;
        int j=n-1;
        while(i<j){
            int sum=res[i][0]+res[j][0];
            if(sum==target){
                return new int[]{Math.min(res[i][1],res[j][1]),
                Math.max(res[i][1],res[j][1])};
            }
            if(sum>target){
                j--;
            }else{
                i++;
            }

        }
        return new int[]{-1,-1};
    }
}
