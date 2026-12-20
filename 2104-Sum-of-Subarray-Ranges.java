class Solution {
    public long subArrayRanges(int[] nums) {
        long sum=0;
        for(int i=0;i<nums.length;i++){
            int max=Integer.MIN_VALUE;
            int min=Integer.MAX_VALUE;

            for(int j=i;j<nums.length;j++){
                max=Math.max(nums[j],max);
                min=Math.min(nums[j],min);

                sum+= (max-min);
            }
        }
        return sum;
    }
}