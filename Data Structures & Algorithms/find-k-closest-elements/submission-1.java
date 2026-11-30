class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        // binary search
        int l = 0, r = arr.length - 1;
        while (l < r) {
            int mid = l + (r - l) / 2;
            if (arr[mid] >= x) r=mid;
            else l=mid+1;
        }
        l = r - 1;
        List<Integer> res = new ArrayList<>();
        while (res.size() < k) {
            if (l >= 0 && r < arr.length) {
                int a = Math.abs(arr[l] - x);
                int b = Math.abs(arr[r] - x);
                if (a <= b) {
                    res.add(arr[l]);
                    l--;
                } else {
                    res.add(arr[r]);
                    r++;
                }
            }
            else if (l < 0) {
                res.add(arr[r]);
                r++;
            } else {
                res.add(arr[l]);
                l--;
            }
        }
        res.sort(Comparator.naturalOrder());
        return res;
    }
}