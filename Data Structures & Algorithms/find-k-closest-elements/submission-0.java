class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        int r = 0;
        List<Integer> res = new ArrayList<>();
        while (r < arr.length && arr[r] <= x) {
            r++;
        }
        int l = r-1;
        while ( res.size() < k) {
            if (l < 0 && r < arr.length) {
                res.add(arr[r]);
                r++;
                continue;
            } else if (r >= arr.length && l >= 0) {
                res.add(arr[l]);
                l--;
                continue;
            }


            if (
                Math.abs(arr[l] - x) < Math.abs(arr[r] - x)
            ) {
                res.add(arr[l]);
                l--;
            }
            else if (
                Math.abs(arr[l] - x) > Math.abs(arr[r] - x)
            ) {
                res.add(arr[r]);
                r++;
            }
            else {
                res.add(arr[l]);
                l--;
            }
        }
        res.sort(Comparator.naturalOrder());
        return res;

        
    }
}