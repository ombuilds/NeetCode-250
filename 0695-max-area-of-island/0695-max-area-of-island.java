class Solution {
    
    int currArea=0;
    public int maxAreaOfIsland(int[][] grid) {
        
        
        int maxArea=0;
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]==1){
                    currArea=0;
                    dfs(grid,i,j);
                    maxArea=Math.max(maxArea,currArea);
                }
                
            }
        }

        return maxArea;
    }

    public void dfs(int[][] grid,int r,int c){
        if(r<0 || r>=grid.length || c<0 || c>=grid[0].length || grid[r][c]==0){
            return;
        }

        grid[r][c]=0;
        currArea++;

        dfs(grid,r-1,c);
        dfs(grid,r+1,c);
        dfs(grid,r,c-1);
        dfs(grid,r,c+1);

        
        
        
    }

}