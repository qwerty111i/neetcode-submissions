/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public int minMeetingRooms(List<Interval> intervals) {
        if (intervals.size() == 0) return 0;

        intervals.sort((a, b) -> Integer.compare(a.start, b.start));
        PriorityQueue<Integer> heap = new PriorityQueue<>();
        for (Interval interval : intervals) {
            if (heap.isEmpty()) {
                heap.offer(interval.end);
            } else {
                if (interval.start < heap.peek()) {
                    heap.offer(interval.end);
                } else {
                    heap.poll();
                    heap.offer(interval.end);
                }
            }
        }

        return heap.size();
    }
}
