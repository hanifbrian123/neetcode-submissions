// merge sort
class Solution {
    public int[] sortArray(int[] nums) {
        return mergesort(0, nums.length-1, nums);
    }
    private int[] mergesort(int l, int r, int[] nums) {
        if (l == r) {
            return new int[] {nums[l]};
        }
        int mid = l + (r - l) / 2;
        int[] left = mergesort(l, mid, nums);
        int[] right = mergesort(mid+1, r, nums);
        int[] merge = new int[r - l + 1];
        int i = 0, j = 0, k = 0;
        while (k < r-l+1) {
            if (i >= left.length) {
                merge[k] = right[j];
                j++;
            } else if (j >= right.length) {
                merge[k] = left[i];
                i++;
            } else {
                if (left[i] <= right[j]) {
                    merge[k] = left[i];
                    i++;
                } else {
                    merge[k] = right[j];
                    j++;
                }
            }
            k++;
        }
        return merge;

    }
}