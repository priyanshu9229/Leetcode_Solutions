class Solution {
    public long zeroFilledSubarray(int[] nums) {
        long res = 0;

        int n = nums.length;

        int i = 0;

        while(i < n) {
           long l = 0;

            if(nums[i] == 0) {
                while(i < n && nums[i] == 0) {
                    i++;
                    l++;
                }
            }
            else i++;

            res += (l)*(l+1)/2;
        }
        return res;
    }
}