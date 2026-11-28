class Solution {
    public int minPathSum(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;

        int[][] dp=new int[m][n];

        int temp=0;
        for(int i=0;i<m;i++){
            dp[i][0]+=temp + grid[i][0];
            temp+=grid[i][0];
        }

        int temp1=0;
        for(int i=0;i<n;i++){
            dp[0][i]=temp1+grid[0][i];
            temp1+=grid[0][i];
        }

        for(int i=1;i<m;i++){
            for(int j=1;j<n;j++){
                
                dp[i][j]=grid[i][j]+Math.min(dp[i-1][j],dp[i][j-1]);
            }
        }

        return dp[m-1][n-1];
    }
}