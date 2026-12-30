class Solution {
    public boolean canJump(int[] nums) {
        int i = 0;
        while (i < nums.length - 1) {
            if (nums[i] == 0) return false;

            int max_i = i+1;
            int maxJump = i+1 + nums[i+1];
            for (int j=i+2; j<=Math.min(nums.length-1, i+nums[i]); j++) {
                if (j + nums[j] > maxJump) {
                    maxJump = j + nums[j];
                    max_i = j;
                }
            }
            i = max_i;
        }
        return true;
    }
}



/*
1  2  0  1  0



3  6  2  3  1  1  1  1  0  0 

*/ 