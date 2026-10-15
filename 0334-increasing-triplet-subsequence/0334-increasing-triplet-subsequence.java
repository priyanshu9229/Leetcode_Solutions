class Solution {
    public boolean increasingTriplet(int[] nums) {
        int count = 0;
        int n = nums.length;
        int i = 0;
        int j = 1;
        
        while(i < j && j < n) {
            if(nums[j] > nums[i]) {
                j++;
                count++;
            }
            else {
                i++;
                j++;
            }
        }
        if(count >= 2) return true;
        return false;
    }
}