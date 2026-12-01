class Solution {
    private static void f(int idx,int target,int[] nums,List<Integer> ans,List<List<Integer>>res){
        if(target==0){
            res.add(new ArrayList<>(ans));
            return;
        }
        if(target<0 || idx>=nums.length){
            return;
        }
        ans.add(nums[idx]);
        f(idx,target-nums[idx],nums,ans,res);
        ans.remove(ans.size()-1);
        f(idx+1,target,nums,ans,res);
    }
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> res=new ArrayList<>();
        f(0,target,nums,new ArrayList<>(),res);
        return res;
    }
}
