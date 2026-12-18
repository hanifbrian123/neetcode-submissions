class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int maxW = weights[0];
        int total = 0;
        for (int w: weights) {
            if (w > maxW) maxW = w; 
            total += w;
        }

        int l=maxW, r=total;
        while (l < r) {
            int mid = l + (r - l) / 2;
            if (check(weights, mid, days)) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l;
    }
    private boolean check(int[] w, int cap, int days) {
        int load = 0, i = 0;
        for (int d=0; d<days; d++) {
            while (i < w.length && load + w[i] <= cap) {
                load += w[i];
                i++;
            }
            load = 0;
        }
        return i >= w.length;
    }


}


/*


n * log(m * n)
*/ 