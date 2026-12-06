class Solution {
    public int minStepsToTarget(int[][] grid, int[] target) {
        int m=grid.length;
        int n=grid[0].length;

        Queue<int[]>q=new ArrayDeque<>();
        int dx[]={-1,0,1,0};
        int dy[]={0,1,0,-1};

        boolean[][]visited=new boolean[m][n];
        int time=1;

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                int num=grid[i][j];
                if((i==0 && (num&1)!=0) ||
                (i==m-1 && (num&4)!=0) ||
                (j==0 && (num&8)!=0) ||
                (j==n-1 && (num&2)!=0)){

                    if(i==target[0] && j==target[1]){
                        return 1;
                    }
                    if(!visited[i][j]){
                        visited[i][j]=true;
                        q.offer(new int[]{i,j});
                    }
                }
            }
        }
        while(!q.isEmpty()){
            int size=q.size();
            for(int i=0;i<size;i++){
                int curr[]=q.poll();
                int row=curr[0];
                int col=curr[1];

                if(row==target[0] && col==target[1])
                return time;

                for(int j=0;j<4;j++){
                    // if any of the direction is closed
                    if((grid[row][col] & (1<<j))==0)
                    continue;

                    int newrow=row+dx[j];
                    int newcol=col+dy[j];

                    if(newrow>=0 && newcol>=0 && newrow<m && newcol<n && !visited[newrow][newcol]){
                        visited[newrow][newcol]=true;
                        q.offer(new int[]{newrow,newcol});
                    }
                }
            }
            time++;
        }
        return -1;      
    }
}