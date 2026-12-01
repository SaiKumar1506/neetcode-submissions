class Solution {
    
    private static void f(int idx,List<Integer> ans,int[] nums,List<List<Integer>> res){
        if(idx==nums.length){
            res.add(new ArrayList<>(ans));
            return;
        }
        ans.add(nums[idx]);
        f(idx+1,ans,nums,res);
        ans.remove(ans.size()-1);
        f(idx+1,ans,nums,res);
    }
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res=new ArrayList<>();
        f(0,new ArrayList<>(),nums,res);
        return res;
    }
}
