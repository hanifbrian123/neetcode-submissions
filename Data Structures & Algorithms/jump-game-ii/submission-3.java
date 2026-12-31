class Solution {
    public int jump(int[] nums) {
        int count = 0, i = 0, n = nums.length;
        while (i<n-1) {
            int maxv = Math.min(i+1 + nums[i+1], n-1);
            int maxi = i+1;
            for (int j=i+2; j<=i+nums[i] && j<n; j++) {
                if (Math.min(j+nums[j], n-1) >= maxv) {
                    maxv = Math.min(j+nums[j], n-1);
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