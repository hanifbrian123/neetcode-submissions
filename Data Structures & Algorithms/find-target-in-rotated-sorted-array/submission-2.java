/*
3  4  5  6  0  1  3
         l     l  r
3  5  6  0  1  2
lr


4,5,6,0,1,2
*/ 

class Solution {
    public int search(int[] nums, int target) {
        int l=0, r=nums.length-1;
        while (l <= r) {
            int mid = l + (r - l) / 2;
            if (nums[mid] == target) {
                return mid;
            }
            if (nums[l] <= nums[mid]) {
                if (target >= nums[l] && target < nums[mid]) {
                    r = mid - 1;
                } else {
                    l = mid + 1;
                }
            } else {
                if (target > nums[mid] && target <= nums[r]) {
                    l = mid + 1;
                } else {
                    r = mid - 1;
                }
            }
        }
        return -1;
    }
}

/*
if l < mid:
    intersection on right mid
    if target >= left && target <= mid:
        target on the left mid
    else
        target on the right mid
elif l >= mid:
    intersection on the left mid
    if target >= mid && target <= right
        target on the right mid
    else
        targe4t on the left mid
3  4  5  6  1  2
l              r


3  4  -1  0  1  2
l               r

1  2  3  4  5  6
l              r





*/