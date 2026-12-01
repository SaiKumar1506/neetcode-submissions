class Solution {
    private static void f(int idx,int target,int[] nums,List<Integer> ans,
    List<List<Integer>> res){
        if(target==0){
            res.add(new ArrayList<>(ans));
            return;
        }
        if(idx>=nums.length || target<0){
            return;
        }
        ans.add(nums[idx]);
        f(idx+1,target-nums[idx],nums,ans,res);
        ans.remove(ans.size()-1);
        while(idx<nums.length-1 && nums[idx]==nums[idx+1]){
            idx++;
        }
        f(idx+1,target,nums,ans,res);
    }
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> res=new ArrayList<>();
        Arrays.sort(candidates);
        f(0,target,candidates,new ArrayList<>(),res);
        return res;
    }
}
