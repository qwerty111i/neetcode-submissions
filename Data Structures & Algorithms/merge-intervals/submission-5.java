class Solution {
    public int[][] merge(int[][] intervals) {
        if (intervals.length == 0) return new int[0][];
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        List<int[]> retList = new ArrayList<>();
        int[] nextInterval = intervals[0];
        retList.add(nextInterval);
        for (int i = 1; i < intervals.length; i++) {
            if (intervals[i][0] <= nextInterval[1]) {
                nextInterval[1] = Math.max(nextInterval[1], intervals[i][1]);
            } else {
                nextInterval = intervals[i];
                retList.add(nextInterval);
            }
        }

        return retList.toArray(new int[retList.size()][]);
    }
}
