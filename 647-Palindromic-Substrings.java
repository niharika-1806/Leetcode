class Solution {
    public int countSubstrings(String s) {
        int n=s.length();
        int dp[][]=new int[n][n];
        int count=n;

        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],1);
        }
        for(int i=n-2;i>=0;i--){
            for(int j=i+1;j<n;j++){
                if(s.charAt(i)==s.charAt(j)){
                    dp[i][j]=dp[i+1][j-1];
                }
                else
                dp[i][j]=0;

                count+=dp[i][j];
            }
        }
        return count;
    }
}