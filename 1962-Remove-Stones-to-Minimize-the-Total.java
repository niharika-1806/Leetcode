class Solution {
    public int minStoneSum(int[] piles, int k) {
        PriorityQueue<Integer>pq=new PriorityQueue<>(
            (a,b) -> Integer.compare(b,a)
        );

        int sum=0;
        for(int pile: piles){
            pq.add(pile);
            sum+=pile;
        }
        while(k-->0){
            int pile=pq.poll();
            pq.add(pile-pile/2);
            sum-=pile/2;
        }
        return sum;
    }
}