class Solution {
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        Deque<int[]> pacificQueue = new ArrayDeque<>();
        int[][] pacificVisited = new int[heights.length][heights[0].length];

        Deque<int[]> atlanticQueue = new ArrayDeque<>();
        int[][] atlanticVisited = new int[heights.length][heights[0].length];

        int[][] dirs = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};
        for (int i = 0; i < heights.length; i++) {
            if (pacificVisited[i][0] == 0) {
                pacificQueue.offer(new int[]{i, 0});
                pacificVisited[i][0] = 1;
            }

            if (atlanticVisited[i][heights[0].length - 1] == 0) {
                atlanticQueue.offer(new int[]{i, heights[0].length - 1});
                atlanticVisited[i][heights[0].length - 1] = 1;
            }
        }

        for (int i = 0; i < heights[0].length; i++) {
            if (pacificVisited[0][i] == 0) {
                pacificQueue.offer(new int[]{0, i});
                pacificVisited[0][i] = 1;
            }
            
            if (atlanticVisited[heights.length - 1][i] == 0) {
                atlanticQueue.offer(new int[]{heights.length - 1, i});
                atlanticVisited[heights.length - 1][i] = 1;
            }
        }

        List<List<Integer>> cellList = new ArrayList<>();
        while (!pacificQueue.isEmpty()) {
            int[] coord = pacificQueue.poll();
            int row = coord[0];
            int col = coord[1];

            for (int[] dir : dirs) {
                int newRow = row + dir[0];
                int newCol = col + dir[1];

                if (newRow >= 0 && newRow < heights.length && newCol >= 0 && newCol < heights[0].length && pacificVisited[newRow][newCol] == 0 && heights[newRow][newCol] >= heights[row][col]) {
                    pacificVisited[newRow][newCol] = 1;
                    pacificQueue.offer(new int[]{newRow, newCol});
                }
            }
        }

        while (!atlanticQueue.isEmpty()) {
            int[] coord = atlanticQueue.poll();
            int row = coord[0];
            int col = coord[1];

            for (int[] dir : dirs) {
                int newRow = row + dir[0];
                int newCol = col + dir[1];

                if (newRow >= 0 && newRow < heights.length && newCol >= 0 && newCol < heights[0].length && atlanticVisited[newRow][newCol] == 0 && heights[newRow][newCol] >= heights[row][col]) {
                    atlanticVisited[newRow][newCol] = 1;
                    atlanticQueue.offer(new int[]{newRow, newCol});
                }
            }
        }

        for (int r = 0; r < atlanticVisited.length; r++) {
            for (int c = 0; c < atlanticVisited[0].length; c++) {
                if (atlanticVisited[r][c] == 1 && pacificVisited[r][c] == 1) {
                    List<Integer> newList = new ArrayList<>(Arrays.asList(r, c));
                    cellList.add(newList);
                }
            }
        }

        return cellList;
    }
}
