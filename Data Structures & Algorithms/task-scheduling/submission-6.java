class Solution {
    public int leastInterval(char[] tasks, int n) {
        PriorityQueue<int[]> readyQueue = new PriorityQueue<>((a, b) -> b[1] - a[1]);
        Deque<int[]> io = new ArrayDeque<>();

        int[] numTasks = new int[26];
        for (char task : tasks) {
            numTasks[task - 'A']++;
        }

        for (int i = 0; i < numTasks.length; i++) {
            if (numTasks[i] > 0) {
                readyQueue.offer(new int[]{i, numTasks[i]});
            }
        }

        int cycles = 0;
        while (!readyQueue.isEmpty() || !io.isEmpty()) {
            if (!readyQueue.isEmpty()) {
                int[] item = readyQueue.poll();
                item[1]--;

                if (item[1] > 0) {
                    io.offer(new int[]{item[0], item[1], cycles});
                }
            }

            while (!io.isEmpty() && cycles - io.peek()[2] >= n) {
                int[] newItem = io.poll();
                readyQueue.offer(new int[]{newItem[0], newItem[1]});
            }

            cycles++;
        }

        return cycles;
    }
}
