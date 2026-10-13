class Solution {
    public long maxAlternatingSum(int[] nums) {
        int n = nums.length;
        int ans[] = new int[n];

        for(int i = 0; i < n; i++) {
            if(nums[i] < 0) nums[i] *= -1;
        }
        long negSum = 0;
        long pstvSum = 0;

        Arrays.sort(nums);
        for(int i = 0; i < n; i++) {
            if(i < n/2) negSum += nums[i]*nums[i];
            else pstvSum += nums[i]*nums[i];
        }
        return pstvSum - negSum;
        
    }
}