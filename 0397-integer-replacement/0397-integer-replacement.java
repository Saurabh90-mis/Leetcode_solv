class Solution {
    public int integerReplacement(int n) {
        return replace((long)n);
    }
        private int replace(long n){
            int res=0;
            if(n<=1) {return 0;}
            if(n%2==0){
                res=1+replace(n/2);
            }else{
                res=1+Math.min(replace(n-1),replace(n+1));
            }
            return res;
    }
}