class Solution {
    public int shortestPathBinaryMatrix(int[][] grid) {
        if(grid[0][0]==1){
            return -1;
        }

        int rows=grid.length;
        int cols=grid[0].length;
        

        Queue<int[]> q=new ArrayDeque<>();
        boolean[][] visited=new boolean[rows][cols];

        int startR=0;
        int startC=0;
        
        q.add(new int[]{startR,startC});
        visited[startR][startC]=true;
        int steps=1;

        int[][] dirs={{-1,0},{1,0},{0,-1},{0,1},{-1,-1},{-1,1},{1,-1},{1,1}};

        while(!q.isEmpty()){
            int size=q.size();

            for(int i=0;i<size;i++){
                int[] curr=q.poll();
                int r=curr[0];
                int c=curr[1];

                if(r==rows-1 && c==cols-1){
                    return steps;
                }

                for(int[] d:dirs){
                    int nr=r+d[0];
                    int nc=c+d[1];

                    if(nr>=0 && nr<rows && nc>=0 && nc<cols && grid[nr][nc]==0 && !visited[nr][nc]){
                        visited[nr][nc]=true;
                        q.offer(new int[]{nr,nc});
                    }
                }
                
            }
            steps++;
            
        }
        return -1;

    }
}