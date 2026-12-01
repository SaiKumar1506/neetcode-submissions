class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        Stack<Double> st=new Stack<>();
        int n=speed.length;
        int[][] ans=new int[n][2];
        for(int i=0;i<n;i++){
            ans[i][0]=position[i];
            ans[i][1]=speed[i];
        }
        Arrays.sort(ans,(a,b)->b[0]-a[0]);
        for(int i=0;i<n;i++){
            double t=(double)(target-ans[i][0])/ans[i][1];
            if(!st.isEmpty() && t<=st.peek()){
              continue;  
            }else{
                st.push(t);
            }
        }
        return st.size();
    }
}
