class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        if (intervals.length == 0) return new int[][] {newInterval};
        List<int[]> res = new ArrayList<>();
        int i = 0, n = intervals.length, start = newInterval[0], end = newInterval[1];

        while (i < n) {
            if (end < intervals[i][0] && (i==0 || intervals[i-1][1] < start)) {
                res.add(new int[] {start, end});
                res.add(new int[] {intervals[i][0], intervals[i][1]});
                i++;
            }
            else if (start <= intervals[i][1] && end >= intervals[i][0]) {
                int startOverlap = Math.min(start, intervals[i][0]);
                int endOverlap = Math.max(start, intervals[i][1]);
                while (i < n && end >= intervals[i][0]) {
                    endOverlap = Math.max(end, intervals[i][1]);
                    i++;
                }
                res.add(new int[] {startOverlap, endOverlap});
            } else {
                res.add(new int[] {intervals[i][0], intervals[i][1]});
                i++;
            }   
        }

        if (intervals[intervals.length-1][1] < start)
            res.add(new int[] {start, end});
        
        int[][] ret = new int[res.size()][2];
        for (int j=0; j<res.size(); j++) {
            ret[j][0] = res.get(j)[0];
            ret[j][1] = res.get(j)[1];
        }
        return ret;
    }
}

// iterate through i ... n-1
// if end less than start_i then append to the result then continue
// if start less than equal start_i or end_i then loop all the overlapping. get `start` overlapping first !:
//     loop forward all intervals. if end greater than or equal start_i, it should be overlapping. set the `end` in each iteration
//     after looping => append `start` and `end` interval to the result


// lastly check if the start of the newinterval greater than the end of the last intervals. then just append to the result
