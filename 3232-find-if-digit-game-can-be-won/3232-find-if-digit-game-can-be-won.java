class Solution {
    public boolean canAliceWin(int[] nums) {
        int sum1 = 0;
        int sum2 = 0;
        for(int i = 0; i < nums.length; i++) {
            if(countdigit(nums[i]) == 1) {
                sum1 += nums[i];
            }
            else sum2 += nums[i];
        }
        if(sum1 > sum2 || sum2 > sum1) return true;
        return false;
    }

        
    
    private int countdigit(int num) {
        int count = 0;
        while(num > 0) {
            int rem = num % 10;
            count++;
            num /= 10;
        }
        return count;
    }
}