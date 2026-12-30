class Solution {
    public int nearestExit(char[][] maze, int[] entrance) {
        int steps=0;
        boolean[][] visited=new boolean[maze.length][maze[0].length];
        
        int startR=entrance[0];
        int startC=entrance[1];

        Queue<int[]> q=new ArrayDeque<>();
        q.offer(new int[]{startR,startC});
        visited[startR][startC]=true;

        int[][] dirs={{-1,0},{1,0},{0,-1},{0,1}};

        while(!q.isEmpty()){
            int size=q.size();

            for(int i=0;i<size;i++){
                int[] curr=q.poll();
                int r=curr[0];
                int c=curr[1];

                boolean isBorder = (r == 0 || c == 0 || r == maze.length - 1 || c == maze[0].length - 1);
                boolean isEntrance = (r == startR && c == startC);

                if (isBorder && !isEntrance) {
                    return steps;
                }

                for(int[] d:dirs){
                    int nr=r+d[0];
                    int nc=c+d[1];

                    if(nr>=0 && nr<maze.length && nc>=0 && nc<maze[0].length && maze[nr][nc]=='.' && !visited[nr][nc]){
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