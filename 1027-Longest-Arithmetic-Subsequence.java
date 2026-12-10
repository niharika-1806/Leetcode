class Solution {
    public int longestArithSeqLength(int[] nums) {
        int n=nums.length;
        int ans=2;

        // ending index, dp[i]-> diff, subsequence length
        HashMap<Integer,Integer>dp[]=new HashMap[n];
        for(int i=0;i<n;i++){
            // diff, subsequence length
            dp[i]=new HashMap<>();
        }

        for(int i=0;i<n;i++){
            for(int j=0;j<i;j++){
                int diff=nums[i]-nums[j];

                // when any dp[j] is 0, we include the current element and set default value as 1
                int len=dp[j].getOrDefault(diff,1)+1;
                dp[i].put(diff,len);
                ans=Math.max(ans,len);
            }
        }
        return ans;
    }
}