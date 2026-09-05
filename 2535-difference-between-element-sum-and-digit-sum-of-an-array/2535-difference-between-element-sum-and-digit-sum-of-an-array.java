class Solution {
    public int differenceOfSum(int[] nums) {
        int elmntSum = 0;
        int dgtSum = 0;
        int sum = 0;
        for(int i = 0; i < nums.length; i++) {
            elmntSum += nums[i];
            int temp = nums[i];
            if(nums[i] >= 10) {
                while(temp > 0) {
                    int rem = temp % 10;
                    sum += rem;
                    temp /= 10;   
                }
            }
            else dgtSum += nums[i];
        }
        return Math.abs(elmntSum - (dgtSum+sum));
    }
}