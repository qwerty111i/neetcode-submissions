class Solution {
    public int[][] merge(int[][] intervals) {
        if (intervals.length == 0) return new int[0][];

        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);

        List<int[]> finalList = new ArrayList<>();
        int[] currInterval = intervals[0];

        finalList.add(currInterval);
        for (int i = 1; i < intervals.length; i++) {
            int[] interval = intervals[i];
            if (currInterval[1] >= interval[0]) {
                currInterval[1] = Math.max(currInterval[1], interval[1]);
            } else {
                currInterval = interval;
                finalList.add(currInterval);
            }
        }

        return finalList.toArray(new int[finalList.size()][2]);
    }
}
