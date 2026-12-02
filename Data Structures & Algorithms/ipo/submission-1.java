class Solution {
    public int findMaximizedCapital(int k, int w, int[] profits, int[] capital) {
        PriorityQueue<Integer[]> maxHeap = new PriorityQueue<>(
            (a, b) -> 
            (a[0] != b[0]) ? Integer.compare(b[0], a[0]) : Integer.compare(b[1], a[1])
        );
        
        int n = profits.length;
        Integer[][] projects = new Integer[n][2];
        for (int i=0; i<n; i++) {
            projects[i] = new Integer[] {profits[i], capital[i]};
        }
        Arrays.sort(projects, (a, b) -> Integer.compare(a[1], b[1]));
        
        int i = 0;
        for (int j=0; j<k; j++) {
            while (i < n && projects[i][1] <= w) {
                maxHeap.offer(projects[i]);
                i++;
            }
            if (maxHeap.isEmpty()) break;
            w += maxHeap.poll()[0];
        }
        return w;

        
    }
}

// 1,4,2,3
// 0,3,1,1

// (0, 1), (1, 2), (1, 3), (3, 4)


// (0, 1) (1, 3) (3, 4) | (1, 2)

// w = 0 + 1 + (-1)



// [] [] [] [] => n ** k


// 2**n
// [] [10, 11, 12, 13]


