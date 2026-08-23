class Solution {
    public int[] concatWithReverse(int[] nums) {
        int len = nums.length*2;
        int ans[] = new int[len];
        for(int i = 0; i < len; i++){
            if(i < nums.length) {
                ans[i] = nums[i];
            }
            else ans[i] = nums[len-i-1];
        }
        return ans;
        
    }
}