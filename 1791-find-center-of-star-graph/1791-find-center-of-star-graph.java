class Solution {
    public int findCenter(int[][] edges) {
        int one=edges[0][0];
        int oneC=0;
        int two=edges[0][1];
        int twoC=0;

        for(int i=0;i<edges.length;i++){
            for(int j=0;j<edges[0].length;j++){
                if(edges[i][j]==one){
                    oneC++;
                }else if(edges[i][j]==two){
                    twoC++;
                }
            }
        }

        if(oneC>twoC){
            return one;
        }else{
            return two;
        }
    }
}