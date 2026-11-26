class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        ArrayList<Integer> ans2=new ArrayList<>();
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int num:nums){
            map.put(num,map.getOrDefault(num,0)+1);
        }
        int[][] ans=new int[map.size()][2];
        int j=0;
        for(int key:map.keySet()){
            ans[j][0]=key;
            ans[j][1]=map.get(key);
            j++;
        }
        Arrays.sort(ans,(a,b)->b[1]-a[1]);
        for(int i=0;i<k;i++){
            ans2.add(ans[i][0]);
        }
        int[] result = new int[ans2.size()];
        for (int i = 0; i < ans2.size(); i++) {
            result[i] = ans2.get(i);
        }
        return result;
    }
}
