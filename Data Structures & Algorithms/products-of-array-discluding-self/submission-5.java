class Solution {
    public int[] productExceptSelf(int[] nums) {
        if (nums.length == 0) return new int[1];

        int[] productArr = new int[nums.length];
        productArr[0] = 1;
        
        int forwardTotal = nums[0];
        for (int i = 1; i < nums.length; i++) {
            productArr[i] = forwardTotal;
            forwardTotal *= nums[i];
        }

        int backwardTotal = nums[nums.length - 1];
        for (int i = nums.length - 2; i >= 0; i--) {
            productArr[i] *= backwardTotal;
            backwardTotal *= nums[i];
        }

        return productArr;
    }
}  
