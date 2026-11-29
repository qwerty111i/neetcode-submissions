class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int[] retArr = new int[temperatures.length];
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i < temperatures.length; i++) {
            while (!stack.isEmpty() && temperatures[i] > temperatures[stack.peek()]) {
                int idx = stack.poll();
                retArr[idx] = i - idx;
            }

            stack.push(i);
        }

        return retArr;
    }
}
