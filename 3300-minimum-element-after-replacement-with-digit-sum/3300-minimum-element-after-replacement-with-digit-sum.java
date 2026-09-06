class Solution {
    public int minElement(int[] nums) {
        for(int i = 0; i < nums.length; i++) {
            int sum = 0;
            while(nums[i] > 0) {
                int rem = nums[i] % 10;
                sum += rem;
                nums[i] /= 10;
            }
            nums[i] = sum;
        }
        int mn = nums[0];
        for(int i = 0; i < nums.length; i++) {
            if(nums[i] < mn) mn = nums[i];
        }
    return mn;        
    }
}