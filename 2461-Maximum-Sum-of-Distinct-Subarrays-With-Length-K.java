class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        HashMap<Integer,Integer>map=new HashMap<>();
        int left=0;
        int right=0;
        long sum=0;
        long maxsum=0;

        while(right<nums.length){
            map.put(nums[right], map.getOrDefault(nums[right],0)+1);
            sum+=nums[right];

            if(right-left+1> k){
                sum-=nums[left];
                map.put(nums[left],map.get(nums[left])-1);

                if(map.get(nums[left])==0)
                map.remove(nums[left]);

                left++;
            }
            if(right-left+1==k && map.size()==k)
            maxsum=Math.max(maxsum,sum);

            right++;
        }
        return maxsum;
    }
}