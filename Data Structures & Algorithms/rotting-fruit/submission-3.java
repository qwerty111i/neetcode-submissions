class Solution {
    public int orangesRotting(int[][] grid) {
        Deque<int[]> queue = new ArrayDeque<>();
        int[][] dirs = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};
        int numFresh = 0;

        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[0].length; c++) {
                if (grid[r][c] == 1) numFresh++;
                if (grid[r][c] == 2) queue.offer(new int[]{r, c});
            }
        }

        if (numFresh == 0) return 0;

        int numMinutes = 0;
        int currIterationSize = 0;
        while (currIterationSize > 0 || queue.size() > 0) {
            if (currIterationSize == 0) {
                currIterationSize = queue.size();
                
                if (numFresh > 0) numMinutes++;
            }

            int[] coords = queue.poll();
            int r = coords[0];
            int c = coords[1];

            for (int[] dir : dirs) {
                int newR = r + dir[0];
                int newC = c + dir[1];

                if (newR >= 0 && newR < grid.length && newC >= 0 && newC < grid[0].length && grid[newR][newC] == 1) {
                    grid[newR][newC] = 2;
                    numFresh--;
                    queue.offer(new int[]{newR, newC});
                }
            }

            currIterationSize--;
        }

        return numFresh == 0 ? numMinutes : -1;
    }
}
