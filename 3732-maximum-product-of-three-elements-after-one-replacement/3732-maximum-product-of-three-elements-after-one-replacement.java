class Solution {
    public long maxProduct(int[] nums) {
        int a = 0, b = 0;

        for (int i=0;i<nums.length;i++) {
            nums[i] = Math.abs(nums[i]);

            if (nums[i] > a) {
                b = a;
                a = nums[i];
            } else if (nums[i] > b) {
                b = nums[i];
            }
        }

        return a * b * 100000;
    }
}