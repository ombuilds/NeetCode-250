class Solution {

    public int findDays(int[] weights, int capacity){
        int days = 1;
        int load = 0;

        for(int i = 0; i < weights.length; i++){
            if(load + weights[i] > capacity){
                days++;
                load = weights[i];
            }
            else{
                load += weights[i];
            }
        }
        return days;
    }
    public int shipWithinDays(int[] weights, int days) {

        int low = 0;
        for(int i = 0; i < weights.length; i++){
            low = Math.max(low, weights[i]);
        }

        int high = 0;
        for(int j = 0; j < weights.length; j++){
            high += weights[j];
        }

        while(low < high){

            int mid = low + (high - low) / 2;
            int noofDays = findDays(weights, mid);

            if(noofDays > days){
                low = mid + 1;
            }
            else{
                high = mid;
            }
        }
        return low;
        
    }
}