class Solution {
    public int jump(int[] nums) {
        if (nums == null || nums.length <= 1) {
            return 0;
        }

        int maxReach = 0;
        int numJumps = 0;
        int currWindow = 0;

        for (int i = 0; i < nums.length - 1; i++) {
            maxReach = Math.max(maxReach, i + nums[i]);
            
            if (currWindow == i) {
                currWindow = maxReach;
                numJumps++;
            }
        }

        return numJumps;
    }
}
