class Solution {
    private static void f(int i,int[] nums,List<Integer> ans,List<List<Integer>> res){
        if(i==nums.length){
            res.add(new ArrayList<>(ans));
            return;
        }
        ans.add(nums[i]);
        f(i+1,nums,ans,res);
        ans.remove(ans.size()-1);
        while(i<nums.length-1 && nums[i]==nums[i+1]){
            i++;
        }
        f(i+1,nums,ans,res);
    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> res=new ArrayList<>();
        Arrays.sort(nums);
        f(0,nums,new ArrayList<>(),res);
        return res;
    }
}
