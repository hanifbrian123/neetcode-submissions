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
        if (intervals.size() == 1) return 1;
        intervals.sort((a, b) -> Integer.compare(a.start, b.start));
        int n = intervals.size();
        int endMin = intervals.get(0).end;
        int res = 0;
        for (int i=0; i<n; i++) {
            if (intervals.get(i).start < endMin) {
                endMin = Math.min(endMin, intervals.get(i).end);
                res++;
            } else {
                endMin = intervals.get(i).end;
            }
        }
        return res;
    }
}


//       |--|
//      |------|
//    |--|
// |--|
// |-----------|
// 0  1  2  3  4  5  6  7  8  9