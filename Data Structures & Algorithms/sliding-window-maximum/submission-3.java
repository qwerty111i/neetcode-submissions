class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        Deque<Integer> queue = new ArrayDeque<>();
        List<Integer> finalList = new ArrayList<>();

        int left = 0;
        for (int i = 0; i < nums.length; i++) {
            while (!queue.isEmpty() && nums[queue.peekLast()] < nums[i]) {
                queue.pollLast();
            }

            queue.offer(i);

            if (i - left + 1 >= k) {
                finalList.add(nums[queue.peek()]);
                left++;

                if (queue.peek() < left) {
                    queue.poll();
                }
            }
        }

        int[] retList = new int[finalList.size()];
        for (int i = 0; i < finalList.size(); i++) {
            retList[i] = finalList.get(i);
        }
        return retList;
    }
}
