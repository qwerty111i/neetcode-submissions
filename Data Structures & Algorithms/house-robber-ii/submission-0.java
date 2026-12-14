class Solution {
    public int rob(int[] nums) {
        if (nums.length == 0) return 0;
        if (nums.length == 1) return nums[0];

        int prev2 = 0;
        int prev = 0;
        int max1 = 0;
        for (int i = 0; i < nums.length - 1; i++) {
            max1 = Math.max(nums[i] + prev2, prev);
            prev2 = prev;
            prev = max1;
        }

        prev2 = 0;
        prev = 0;
        int max2 = 0;
        for (int i = 1; i < nums.length; i++) {
            max2 = Math.max(nums[i] + prev2, prev);
            prev2 = prev;
            prev = max2;
        }

        return Math.max(max1, max2);
    }
}
