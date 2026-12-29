class Solution {
    public int numIslands(char[][] grid) {
        boolean[][] visited=new boolean[grid.length][grid[0].length];
        int islands=0;
        
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]=='1' && !visited[i][j]){
                    islands++;
                    dfs(grid,i,j,visited);
                }
            }
        }
        return islands;
        
    }

    public void dfs(char[][] grid,int r,int c,boolean[][] visited){
        int rows=grid.length;
        int cols=grid[0].length;

        if(c<0 || c>=cols || r<0 || r>=rows || grid[r][c]=='0'|| visited[r][c]){
            return;
        }

        visited[r][c]=true;

        int[] dirs = {-1, 0, 1, 0, -1};

        for (int i = 0; i < 4; i++) {
            int nr = r + dirs[i];
            int nc = c + dirs[i + 1];
            dfs(grid,nr,nc,visited);
        }   
    }
}