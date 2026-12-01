class Solution {
    public int countDominantElements(int[] nums) {
        int n=nums.length;
        if(n==1) return 1;
        int r=0;
        if(nums[1]<=nums[0]) r++;
        if(nums[n-2] <=nums[n-1]) r++;
        for(int i=1;i<n-1;i++){
            if(nums[i-1]+nums[i+1]<=nums[i]*2) r++;
        }
        return r;
    }
}