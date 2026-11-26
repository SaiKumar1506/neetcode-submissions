class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq=new PriorityQueue<>       (Collections.reverseOrder());
        for(int num:stones){
            pq.offer(num);
        }
        while(pq.size()>1){
            int x=0;
            int y=0;
            if(pq.size()>=2){
                x=pq.poll();
                y=pq.poll();
            }
            
            if(x==y) continue;
            else{
                pq.offer(Math.abs(x-y));
            }
        }
        return pq.isEmpty()?0:pq.peek();
    }
}
