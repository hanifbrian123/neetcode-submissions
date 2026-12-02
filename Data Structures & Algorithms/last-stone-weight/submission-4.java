class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> Integer.compare(b, a));
        for (int s: stones) pq.offer(s);
        while (pq.size() > 1) {
            int a = pq.poll();
            int b = pq.poll();
            if (a > b) pq.offer(a - b);
        }
        if (pq.size() == 0) return 0;
        else return pq.poll();
    }
}
