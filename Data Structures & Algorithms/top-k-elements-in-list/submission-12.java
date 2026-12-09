class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> freqMap = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            freqMap.put(nums[i], freqMap.getOrDefault(nums[i], 0) + 1);
        }

        PriorityQueue<Integer> heap = new PriorityQueue<>((a, b) -> freqMap.get(a) - freqMap.get(b));
        for (int num : freqMap.keySet()) {
            heap.offer(num);
            if (heap.size() > k) heap.poll();
        }

        int[] retArr = new int[k];
        for (int i = 0; i < k; i++) {
            retArr[i] = heap.poll();
        }

        return retArr;
    }
}
