class Solution {
    public int findPairs(int[] nums, int k) {
        int n=nums.length;
        int count=0;
        HashMap<Integer,Integer>freq=new HashMap<>();

        for(int num: nums){
            freq.put(num,freq.getOrDefault(num,0)+1);
        }
        for(int num: freq.keySet()){
            if(k==0 && freq.get(num)>=2){
                count++;
            }
            else if(k>0 && freq.containsKey(num+k)){
                count++;
            }
        }
        return count;
    }
}