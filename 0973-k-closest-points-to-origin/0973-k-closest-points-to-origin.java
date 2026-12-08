class Solution {
    public int[][] kClosest(int[][] points, int k) {
        Queue<int[]> pq=new PriorityQueue<int[]>((p1,p2)-> Integer.compare((p2[0]*p2[0]+p2[1]*p2[1]),(p1[0]*p1[0]+p1[1]*p1[1])));

        for(int i=0;i<points.length;i++){
            pq.add(points[i]);
            if(pq.size()>k){
                pq.poll();
            }
        }

        int[][] arr=new int[k][2];
        while(k>0){
            arr[--k]=pq.poll();
        }

        return arr;
    }
}