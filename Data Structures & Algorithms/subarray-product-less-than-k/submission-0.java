class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        if (nums.length == 0) return 0;

        int totalSubarrays = 0;
        int runningProduct = 1;

        int left = 0;
        for (int i = 0; i < nums.length; i++) {
            runningProduct *= nums[i];
            while (runningProduct >= k && left <= i) {
                runningProduct /= nums[left];
                left++;
            }

            totalSubarrays += i - left + 1;
        }

        return totalSubarrays;
    }
}