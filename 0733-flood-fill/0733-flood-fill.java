class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        boolean[][] visited=new boolean[image.length][image[0].length];
        int curr=image[sr][sc];
        if(curr==color){
            return image;
        }
        dfs(image,sr,sc,color,visited,curr);

        return image;
    }

    public void dfs(int[][] image,int r,int c,int color,boolean[][] visited,int curr){
        int rows=image.length;
        int cols=image[0].length;

        if(r<0 || r>=rows || c<0 || c>=cols || image[r][c]!=curr || visited[r][c]){
            return;
        }

        
        image[r][c]=color;
        visited[r][c]=true;
        

        int dirs[][]={{-1,0},{1,0},{0,-1},{0,1}};
        for(int[] d:dirs){
            int nr=r+d[0];
            int nc=c+d[1];
            dfs(image,nr,nc,color,visited,curr);
        }
    }
}