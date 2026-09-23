class Solution {
    public int findNumbers(int[] nums) {
        int ans = 0;
        for(int i = 0; i < nums.length; i++) {
            if(countdigit(nums[i]) % 2 == 0) ans++;
        }  
        return ans;   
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
