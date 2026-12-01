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
