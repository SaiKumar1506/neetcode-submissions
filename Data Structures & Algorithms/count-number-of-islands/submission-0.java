class Solution {
    private static void bfs(int i,int j,boolean[][] vis,char[][] grid,int m,int n){
        Queue<int[]> q=new LinkedList<>();
        q.add(new int[]{i,j});
        vis[i][j]=true;
        int[] drow = {-1, 0, 1, 0};
        int[] dcol = {0, 1, 0, -1};
        while(!q.isEmpty()){
            int[] nums=q.poll();
            int first=nums[0];
            int second=nums[1];
            for(int k=0;k<4;k++){
                
                int nrow=first+drow[k];
                int ncol=second+dcol[k];
                if(ncol>=0 && ncol<n && nrow>=0 && nrow<m && !vis[nrow][ncol] && grid[nrow][ncol]=='1'){
                    q.add(new int[]{nrow,ncol});
                    vis[nrow][ncol]=true;
                    }
                
            }
        }
    }
    public int numIslands(char[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        boolean[][] vis=new boolean[m][n];
        int count=0;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]=='1' && !vis[i][j]){
                    count++;
                    bfs(i,j,vis,grid,m,n);
                }
            }
        }
        return count;
    }
}
