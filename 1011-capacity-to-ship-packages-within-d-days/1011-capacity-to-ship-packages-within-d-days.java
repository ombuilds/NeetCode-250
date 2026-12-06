class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int start=maxEle(weights);
        int end=sum(weights);
        
        while(start<=end){
            int mid=(start+end)/2;
            int reqdays=daysReq(weights,mid);
            if(reqdays<=days){
                end=mid-1;
            }else{
                start=mid+1;
            }
        }
        return start;
    }

    public int sum(int[] nums){
        int res=0;
        for(int num:nums){
            res+=num;
        }
        return res;
    }
    public int maxEle(int[] nums){
        int max=nums[0];
        for(int num:nums){
            max=Math.max(max, num);
        }
        return max;
    }

    public int daysReq(int[] weights, int cap){
        int days=1,load=0;
        for(int i=0;i<weights.length;i++){
            if(load+weights[i]>cap){
                days++;
                load=weights[i];
            }else{
                load+=weights[i];
            }
        }
        return days;
    }
}