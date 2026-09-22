class Solution {
    public int[] runningSum(int[] nums) {
        int ans[] = new int[nums.length];
        ans[0] = nums[0];
        int prev = 0;
        for(int i = 0; i < nums.length-1; i++) {
            prev += nums[i];
            ans[i+1] = nums[i+1] + prev;
        }
        return ans;
        
    }
}