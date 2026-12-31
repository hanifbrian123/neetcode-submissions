class Solution {
    public int jump(int[] nums) {
        int count = 0, i = 0;
        while (i<nums.length-1) {
            int maxv = i+1 + nums[i+1];
            int maxi = i+1;
            for (int j=i+2; j<=i+nums[i] && j<nums.length; j++) {
                if (j+nums[j] >= maxv) {
                    maxv = j+nums[j];
                    maxi = j;
                }
            }
            i = maxi;
            count++;
        }
        return count;
        
    }
}



/*
2  4  1  1  1  1
               i

               2,1,2,1,0

*/ 