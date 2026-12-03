class Solution {
    public int reverse(int x) {
        
        
        int rev=0;
        
        while(x!=0){
            int rem=x%10;
            int new_rev=rev*10+rem;
            if((new_rev-rem)/10!=rev){
                return 0;
            }
            rev=new_rev;
            x/=10;
        }

        return rev;
        
    }
}