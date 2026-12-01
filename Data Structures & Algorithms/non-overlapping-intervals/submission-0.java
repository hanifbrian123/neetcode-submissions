class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        int end = -60000, n = intervals.length, res = 0;
        for (int i=0; i<n; i++) {
            if (intervals[i][0] >= end) {
                end = intervals[i][1];
            } else {
                res++;
                end = Math.min(end, intervals[i][1]);
            }
       }
       return res;
    }
}


// |-||-----|
// 1  2  3  4  5  6  7
// |--------|

//         |---|
//       |-----|
//     |---|
// |--|
// |-----|
// 1  2  3  4  5  6  7


// greater than or equal is non overlap
// less than is overlap