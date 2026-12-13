class Solution {
    public int trap(int[] height) {
        int totalRainWater = 0;

        int leftMax = 0;
        int rightMax = 0;

        int left = 0;
        int right = height.length - 1;
        while (left < right) {
            leftMax = Math.max(height[left], leftMax);
            rightMax = Math.max(height[right], rightMax);

            if (height[left] > height[right]) {
                if (height[right] < rightMax) {
                    totalRainWater += rightMax - height[right];
                }
                right--;
            } else {
                if (height[left] < leftMax) {
                    totalRainWater += leftMax - height[left];
                }
                left++;
            }
        }

        return totalRainWater;
    }
}
