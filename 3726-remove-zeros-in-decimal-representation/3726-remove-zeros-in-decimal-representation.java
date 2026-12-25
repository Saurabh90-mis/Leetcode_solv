class Solution {
    public long removeZeros(long n) {
        long ans=0,mul=1;

        while (n>0){
            if(n%10!=0){
                ans+=(n%10) * mul;
                mul*=10;
            }
            n/=10;
        }
        return ans;
    }
}