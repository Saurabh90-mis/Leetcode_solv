class Solution {
    public long extremumRatioSum(int[] nums) {
        long n= nums.length;
        int c = 1;

        for (int i = 1; i < nums.length; i++) {
            if (nums[i] == nums[i - 1]) {
            n += c;
            c++;
            } else {
                c = 1;
            }
        }

        return n;
    }
}