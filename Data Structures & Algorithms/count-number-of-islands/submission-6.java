class Solution {
    public int numIslands(char[][] grid) {
        int numIslands = 0;

        Deque<int[]> queue = new ArrayDeque<>();
        int[][] dirs = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};

        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[0].length; c++) {
                if (grid[r][c] == '1') {
                    numIslands++;

                    grid[r][c] = '0';
                    queue.offer(new int[]{r, c});

                    while (queue.size() > 0) {
                        int[] coords = queue.poll();
                        int currR = coords[0];
                        int currC = coords[1];

                        for (int[] dir : dirs) {
                            int newR = currR + dir[0];
                            int newC = currC + dir[1];
                            if (newR >= 0 && newR < grid.length && newC >= 0 && newC < grid[0].length && grid[newR][newC] == '1') {
                                grid[newR][newC] = '0';
                                queue.offer(new int[]{newR, newC});
                            }
                        }
                    }
                }
            }
        }

        return numIslands;
    }
}