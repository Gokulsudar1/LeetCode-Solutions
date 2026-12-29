class Solution {
    public int incremovableSubarrayCount(int[] nums) {
        int n = nums.length;
        int count = 0;
        for(int i = 0; i < n; i++) {
            for(int j = i; j < n; j++) {
                int prev = -1;
                boolean flag = true;
                for(int k = 0; k < n; k++) {
                    if(k >= i && k <= j)
                        continue;
                    if(prev >= nums[k]) {
                        flag = false;
                        break;
                    }
                    prev = nums[k];
                }
                if(flag)
                    count++;
            }
        }
        return count;
    }
}