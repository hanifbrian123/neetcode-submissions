class Solution {
    public int[] minInterval(int[][] intervals, int[] queries) {
        int n=intervals.length, m=queries.length;
        int[][] qIdx = new int[m][2]; // [q, idx]
        for (int i=0; i<m; i++) {
            qIdx[i][0] = queries[i];
            qIdx[i][1] = i;
        }
        Arrays.sort(qIdx, (a, b) -> a[0] - b[0]);
        Arrays.sort(intervals, (a, b) -> a[0] != b[0] ? a[0] - b[0] : a[1] - b[1]);

        
        PriorityQueue<int[]> minHeap = new PriorityQueue<>(
            (a, b) -> a[0] != b[0] ? a[0] - b[0] : a[1] - b[1]
        ); // [length interval, end]
        int[] res = new int[m]; 
        Arrays.fill(res, -1);
        
        int i = 0;
        for (int[] qi: qIdx) {
            int q = qi[0];
            int idx = qi[1];

            while (i < n && intervals[i][0] <= q) {
                minHeap.offer(new int[] {intervals[i][1] - intervals[i][0] + 1, intervals[i][1]});
                i++;
            }

            while (!minHeap.isEmpty() && minHeap.peek()[1] < q) {
                minHeap.poll();
            }

            if (!minHeap.isEmpty()) res[idx] = minHeap.peek()[0];
        }
        return res;
    }
}


/*
[1,3],[2,3],[3,6],[6,6],[8,9]
                    i
1 2 3 6 7 8




*/ 