class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq=new PriorityQueue<>(Collections.reverseOrder());
        for(int i=0;i<stones.length;i++){
            pq.offer(stones[i]);
        }
        while(pq.size()>=1){
           if(pq.size()==1){
            return pq.poll();
           }
           else {
            int x=pq.poll();
            int y=pq.poll();
            if(x>y){
                pq.offer(x-y);
            }
           }
        }
        return 0;
    }
}
