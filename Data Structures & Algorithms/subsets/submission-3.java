class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> retList = new ArrayList<>();
        backtrack(retList, new ArrayList<>(), nums, 0);

        return retList;
    }

    private void backtrack(List<List<Integer>> retList, List<Integer> currList, int[] nums, int start) {
        retList.add(new ArrayList<>(currList));

        for (int i = start; i < nums.length; i++) {
            currList.add(nums[i]);
            backtrack(retList, currList, nums, i + 1);
            currList.remove(currList.size() - 1);
        }
    }
}
