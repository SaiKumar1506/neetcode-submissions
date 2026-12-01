class Solution {
    private static void f(int n,int open,int close,String str,List<String> ans){
        if(str.length()==2*n){
            ans.add(str);
        }
        if(open<n){
            f(n,open+1,close,str+"(",ans);
        }
        if(close<open){
            f(n,open,close+1,str+")",ans);
        }
    }
    public List<String> generateParenthesis(int n) {
        List<String> ans=new ArrayList<>();
        f(n,0,0,"",ans);
        return ans;
    }
}
