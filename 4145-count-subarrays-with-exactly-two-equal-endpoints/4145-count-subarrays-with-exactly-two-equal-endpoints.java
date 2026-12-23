class Solution {
    public int countSubarrays(int[] nums) {
        Arrays.sort(nums);
        int cnt=0, res=0;
        for(int i=0;i<nums.length-1;i++){
            if(nums[i]==nums[i+1]){
                cnt++;
                continue;
            }
            res+=cnt;
            cnt=0;
        }
        res+=cnt;
        return res;
    }
}