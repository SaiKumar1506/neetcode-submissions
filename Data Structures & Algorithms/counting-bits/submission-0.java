class Solution {
    private int f(int num){
        int c=0;
        while(num!=0){
            c+=(num&1);
            num=num>>>1;
        }
        return c;
    }
    public int[] countBits(int n) {
        int[] nums=new int[n+1];
        for(int i=0;i<=n;i++){
            int c=f(i);
            nums[i]=c;
        }
        return nums;
    }
}
