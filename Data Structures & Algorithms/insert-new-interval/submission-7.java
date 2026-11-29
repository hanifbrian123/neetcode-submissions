class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        int n = intervals.length, start = newInterval[0], end = newInterval[1], i = 0;
        List<int[]> res = new ArrayList<>();
        while (i < n && intervals[i][1] < start) {
            res.add(intervals[i]);
            i++;
        }

        while (i < n && end >= intervals[i][0]) {
            start = Math.min(start, intervals[i][0]);
            end = Math.max(end, intervals[i][1]);
            i++;
        }
        res.add(new int[] {start, end});

        while (i < n) {
            res.add(intervals[i]);
            i++;
        }

        return res.toArray(new int[res.size()][2]);
    }
}
