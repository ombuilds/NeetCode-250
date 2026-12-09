class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        Deque<Integer> q = new LinkedList<>();
        int[] res=new int[nums.length-k+1];
        int i=0,j=0;
        
        while(j<nums.length){
            if(q.size()==0){
                q.add(nums[j]);
            }else{
                while(q.size()>0 && q.peekLast()<nums[j]){
                    q.removeLast();
                }
                q.add(nums[j]);
            }

            if(j-i+1<k){
                j++;
            }else if(j-i+1==k){
                res[i]=q.peek();

                if(nums[i]==q.peek()){
                    q.removeFirst();
                }
                i++;
                j++;
            }
        }

        return res;

        
    }
}