class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> retList = new ArrayList<>();
        backtrack(retList, new ArrayList<>(), nums, 0, target);
        return retList;
    }

    private void backtrack(List<List<Integer>> retList, List<Integer> currList, int[] nums, int startIdx, int remaining) {
        if (remaining == 0) {
            retList.add(new ArrayList<>(currList));
        } else if (remaining < 0) {
            return;
        }

        for (int i = startIdx; i < nums.length; i++) {
            currList.add(nums[i]);
            backtrack(retList, currList, nums, i, remaining - nums[i]);
            currList.remove(currList.size() - 1);
        }
    }
}
