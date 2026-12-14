class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> subsetList = new ArrayList<>();
        backtrack(nums, subsetList, new ArrayList<>(), 0);
        return subsetList;
    }

    public void backtrack(int[] nums, List<List<Integer>> fullList, ArrayList<Integer> currList, int idx) {
        fullList.add(new ArrayList<>(currList));

        for (int i = idx; i < nums.length; i++) {
            currList.add(nums[i]);
            backtrack(nums, fullList, currList, i + 1);
            currList.remove(currList.size() - 1);
        }
    }
}
