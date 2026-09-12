class Solution {
    public int[] getFinalState(int[] nums, int k, int multiplier) {
        while(k-- > 0) {
            // int min = Integer.MAX_VALUE; here i try to find min element then its index but we can direcly find min element with its index
            int minIdx = 0;
            for(int i = 1; i < nums.length; i++) {
                if(nums[i] < nums[minIdx]) minIdx = i;
            }
           nums[minIdx] = multiplier*nums[minIdx];
        }
        return nums;
        
    }
}