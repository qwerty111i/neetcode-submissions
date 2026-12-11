class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int left = 0;
        int currSum = 0;

        int currSmallest = Integer.MAX_VALUE;
        for (int i = 0; i < nums.length; i++) {
            currSum += nums[i];
            while (currSum >= target) {
                currSmallest = Math.min(currSmallest, i - left + 1);
                currSum -= nums[left];
                left++;
            }
        }

        return currSmallest == Integer.MAX_VALUE ? 0 : currSmallest;
    }
}