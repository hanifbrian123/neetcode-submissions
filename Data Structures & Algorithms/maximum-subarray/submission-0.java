class Solution {
    public int maxSubArray(int[] nums) {
        int curSum = 0;
        int res = nums[0];
        for (int n: nums) {
            curSum += n;
            res = Math.max(res, curSum);
            if (curSum < 0) {
                curSum = 0;
            }
        }
        return res;
    }
}


/*

[2,-3,4,-2,2,1,-3,4] i


    l

2 4 4 6 -2 -3 4


2 1 -2 -2 2 1

4 -5 4 4

*/ 