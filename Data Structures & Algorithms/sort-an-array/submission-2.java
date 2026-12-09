
class Solution {
    Random rand = new Random();
    public int[] sortArray(int[] nums) {
        qsort(0, nums.length-1, nums);
        return nums;
    }
    private void qsort(int s, int e, int[] nums) {
        if (s >= e) return;
        int r = rand.nextInt(s, e+1);

        swap(s, r, nums);

        int storeIndex = s+1;
        for (int i=s+1; i<e+1; i++) {
            if (nums[i] <= nums[s]) {
                swap(i, storeIndex, nums);
                storeIndex++;
            }
        }
        swap(s, storeIndex-1, nums);
        qsort(s, storeIndex-2, nums);
        qsort(storeIndex, e, nums);
    }
    private void swap(int i, int j, int[] nums) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}


/*
10  9  1  1  1  2  3  1


*/ 