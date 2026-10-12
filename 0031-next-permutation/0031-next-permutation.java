class Solution {
    public void nextPermutation(int[] nums) {
        int n = nums.length;
        int gola_idx = -1;

        for(int i = n-1; i > 0; i--) {
            if(nums[i-1] < nums[i]) {
                gola_idx = i-1;
                break;
            }
        }
        if(gola_idx != -1) {
            int swap_idx = gola_idx;
            for(int j = n-1; j >= gola_idx + 1; j--) {
                if(nums[gola_idx] < nums[j]) {
                    swap_idx = j;
                    break;
                }
            }
        
        //swap
        int temp = nums[gola_idx];
        nums[gola_idx] = nums[swap_idx];
        nums[swap_idx] = temp;
        }

        //reverse array from gola_idx
        int l = gola_idx + 1;
        int r = n - 1;
        while(l < r) {
            int temp1 = nums[l];
            nums[l] = nums[r];
            nums[r] = temp1;
            l++;
            r--;
        }
    }
}

//to understand gola go code stry with mic