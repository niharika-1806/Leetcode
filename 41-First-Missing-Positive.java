class Solution {
    public int firstMissingPositive(int[] nums) {
        int n=nums.length;
        int i=0;
        while(i<n){
            if(nums[i]>=1 && nums[i]<=n){
                int correctindx=nums[i]-1;
                if(nums[i]!=nums[correctindx]){
                    int temp=nums[i];
                    nums[i]=nums[correctindx];
                    nums[correctindx]=temp;
                }
                else
                i++;
            }
            else
            i++;
        }
        for(int j=0;j<n;j++){
            if(nums[j]!=j+1){
                return j+1;
            }
        }
        return n+1;
    }
}