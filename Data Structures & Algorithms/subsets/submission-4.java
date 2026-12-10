class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> finalList = new ArrayList<>();
        backtrack(finalList, new ArrayList<>(), nums, 0);
        return finalList;
    }

    private void backtrack(List<List<Integer>> finalList, ArrayList<Integer> currList, int[] nums, int startIdx) {
        finalList.add(new ArrayList<>(currList));

        for (int i = startIdx; i < nums.length; i++) {
            currList.add(nums[i]);
            backtrack(finalList, currList, nums, i + 1);
            currList.remove(currList.size() - 1);
        }
    }
}
