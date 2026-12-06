class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int left=1;
        int right=maxEle(piles);

        while(left<=right){
            int mid=(right+left)/2;
            int totalHour=reqTime(piles,mid);
            if(totalHour<=h){
                right=mid-1;
            }else{
                left=mid+1;
            }

        }
        return left;
    }

    public int maxEle(int[] nums){
        int max=nums[0];
        for(int x:nums){
            max=Math.max(max,x);
        }
        return max;
    }

    public int reqTime(int[] piles, int hourly){
        int totalHour=0;
        for(int i=0;i<piles.length;i++){
            totalHour+=(int)Math.ceil((double)piles[i]/hourly);
        }
        return totalHour;
    }
}