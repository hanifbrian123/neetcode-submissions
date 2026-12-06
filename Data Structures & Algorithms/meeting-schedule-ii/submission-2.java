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
        int n=intervals.size();
        Integer[] startList = new Integer[n];
        Integer[] endList = new Integer[n];
        for (int i=0; i<n; i++) {
            startList[i] = intervals.get(i).start;
            endList[i] = intervals.get(i).end;
        }
        Arrays.sort(startList);
        Arrays.sort(endList);
        int res = 0, count = 0, j = 0;
        for (int i=0; i<n; i++) {
            if (endList[j] > startList[i]) {
                count++;
                res = Math.max(res, count);
            } else {
                while (endList[j] <= startList[i]) {
                    j++;
                    count--;
                };

            }
        }

        return res;

    }
}

/*
   |--|
|--|
|--------|
1  2  3  4  5  6  7
s = 1 1 2
e = 2 3 4
cnt = 2
*/



// 0 0 1 3 3 
//         i
// count = 3
// 1 3 4 5 5
//     j
//          |------|
//          |------|
//    |--------|
// |--------|
// |--|
// 0  1  2  3  4  5  6  7  8  9

//       |--|
//      |------|
//    |--|
// |-----------|
// |--|
// 0  1  2  3  4  5  6  7  8  9



// 0 0 1 3 3
//         i
// count = 3
// 1 3 4 5 5
//     j



// room = 4, 3, 
