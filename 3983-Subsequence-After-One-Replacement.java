class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int i=0,j=0;
        int n=s.length();

        for(char ch: t.toCharArray()){
            int prev=i;

            if(i<n && s.charAt(i)==ch){
                i++;
            }
            if(j<n && s.charAt(j)==ch){
                j++;
            }
            if(prev<n){
                j=Math.max(j,prev+1);
            }
        }
        return j==n || i==n;
    }
}