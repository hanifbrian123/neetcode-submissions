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
    public boolean canAttendMeetings(List<Interval> intervals) {
        // Arrays.sort(intervals, (a, b) -> Integer.compare(a.start, b.start));
        intervals.sort((a, b) -> a.start != b.start ? Integer.compare(a.start, b.start) : Integer.compare(a.end, b.end));
        int end = -1, n = intervals.size();
        for (int i=0; i<n; i++) {
            if (intervals.get(i).start >= end) {
                end = intervals.get(i).end;
            } else {
                return false;
            }
        }
        return true;
    }
}
