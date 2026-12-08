class Solution {
    public int longestIncreasingPath(int[][] matrix) {
        int m=matrix.length;
        int n=matrix[0].length;

        int outdegree[][]=new int[m][n];
        int dp[][]=new int[m][n];

        int dx[]={-1,0,1,0};
        int dy[]={0,1,0,-1};

        Queue<int[]>q=new ArrayDeque<>();

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                dp[i][j]=1;

                for(int k=0;k<4;k++){
                    int newrow=i+dx[k];
                    int newcol=j+dy[k];

                    if(newrow>=0 && newcol>=0 && newrow<m && newcol<n && matrix[newrow][newcol]>matrix[i][j])
                    outdegree[i][j]++;

                }
                if(outdegree[i][j]==0){
                    q.offer(new int[]{i,j});
                }
            }
        }
        int ans=0;

        while(!q.isEmpty()){
            int size=q.size();
            ans++;
            for(int i=0;i<size;i++){
                int curr[]=q.poll();
                int row=curr[0];
                int col=curr[1];

                for(int k=0;k<4;k++){
                    int newrow=row+dx[k];
                    int newcol=col+dy[k];

                    if(newrow>=0 && newcol>=0 && newrow<m && newcol<n && matrix[newrow][newcol]<matrix[row][col]){
                        dp[newrow][newcol]=Math.max(dp[newrow][newcol],dp[row][col]+1);
                        
                        outdegree[newrow][newcol]--;

                        if(outdegree[newrow][newcol]==0){
                            q.offer(new int[]{newrow,newcol});
                        }
                    }
                }
            }
        }
        return ans;
    }
}